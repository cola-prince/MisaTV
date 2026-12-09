import 'dart:async';

import 'package:flutter_test/flutter_test.dart';

import 'package:kniephos/core/utils/async_serial_queue.dart';

void main() {
  group('AsyncSerialQueue', () {
    test('runs tasks in order without overlapping them', () async {
      final queue = AsyncSerialQueue();
      final firstGate = Completer<void>();
      final order = <String>[];
      var active = false;
      var overlapped = false;

      Future<String> enqueue(String name, {bool wait = false}) {
        return queue.run(() async {
          if (active) overlapped = true;
          active = true;
          order.add('start:$name');
          if (wait) await firstGate.future;
          order.add('end:$name');
          active = false;
          return name;
        });
      }

      final first = enqueue('first', wait: true);
      final second = enqueue('second');
      await Future<void>.delayed(Duration.zero);

      expect(order, ['start:first']);
      firstGate.complete();
      expect(await Future.wait([first, second]), ['first', 'second']);
      expect(overlapped, isFalse);
      expect(order, ['start:first', 'end:first', 'start:second', 'end:second']);
    });

    test(
      'a closed host can reject a request queued behind an active call',
      () async {
        final queue = AsyncSerialQueue();
        final firstGate = Completer<void>();
        var alive = true;
        var invocations = 0;

        final first = queue.run(() async {
          await firstGate.future;
          return 'done';
        });
        final queued = queue.run(() async {
          if (!alive) return null;
          invocations++;
          return 'played';
        });

        alive = false;
        firstGate.complete();

        expect(await first, 'done');
        expect(await queued, isNull);
        expect(invocations, 0);
      },
    );

    test('a failed task does not block later requests', () async {
      final queue = AsyncSerialQueue();
      final failed = queue.run<String>(() async {
        throw StateError('request failed');
      });
      final next = queue.run(() async => 'next request');

      await expectLater(failed, throwsA(isA<StateError>()));
      expect(await next, 'next request');
    });
  });
}

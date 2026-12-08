import 'dart:io';
import 'dart:typed_data';

import 'package:path/path.dart' as p;

import '../../core/logging/app_log.dart';

/// Publishes the synthesized shim even if the optional array repair fails.
/// The repair callback returns false when the input already needs no changes.
Future<void> publishPayloadShim({
  required File output,
  required Uint8List bytes,
  required Future<bool> Function(File input, File output)? repair,
  required Future<bool> Function(File output) isValidRepair,
}) async {
  final staging = await output.parent.createTemp('shim-');
  try {
    final input = File(p.join(staging.path, 'input.jar'));
    await input.writeAsBytes(bytes, flush: true);
    var product = input;
    if (repair != null) {
      final fixed = File(p.join(staging.path, 'fixed.jar'));
      try {
        if (await repair(input, fixed)) {
          if (!await isValidRepair(fixed)) {
            throw const FormatException('修复产物不是有效的类 JAR');
          }
          product = fixed;
        }
      } catch (error) {
        AppLog.w('jar', '载荷数组初始化修复失败: $error');
      }
    }
    await product.rename(output.path);
  } finally {
    try {
      await staging.delete(recursive: true);
    } on FileSystemException catch (error) {
      AppLog.w('jar', '载荷修复临时目录清理失败: $error');
    }
  }
}

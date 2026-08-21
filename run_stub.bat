@echo off

if not exist dumps mkdir dumps

java ^
  -Xmx64m ^
  -XX:+HeapDumpOnOutOfMemoryError ^
  -XX:HeapDumpPath=./dumps ^
  -jar build\libs\test-stub-0.0.1-SNAPSHOT.jar

pause
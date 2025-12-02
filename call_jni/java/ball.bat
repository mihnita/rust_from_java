del target\surefire-reports\*.dumpstream
call mvn -q package
grep -r -o "'SPY.*" target/surefire-reports/*-jvmRun1.dumpstream

# Disc access scheduling simulation

This is a simulation written in Java designed to compare the performance of standard disc scheduling algorithms (FCFS, SSTF, SCAN, C-SCAN) in terms of total head movement. This simulation also includes algorithms that handle real-time requests (EDF, FD-SCAN).

## Request representation
```Java
int arrivalTime;
int blockNumber;
int deadline;
boolean isRealTime;
boolean handled;
```
import services.SimulationService;

public class Main {
    public static void main(String[] args) {
        int requestsNumber = 50;
        int numberOfBlocks = 200;
        int arrivalRange = 20;
        int deadlineRange = 120;
        int minDeadline = 30;
        int realTimeRequestsChance = 10;
        int head = 0;
        int numberOfQueues = 100;
        int currentDirection = 1;

        SimulationService.runSimulation(requestsNumber, numberOfBlocks, arrivalRange, deadlineRange, minDeadline, realTimeRequestsChance, head, numberOfQueues, currentDirection);
    }
}
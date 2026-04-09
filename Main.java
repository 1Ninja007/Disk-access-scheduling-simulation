import services.SimulationService;

public class Main {
    public static void main(String[] args) {
        int requestsNumber = 100;
        int numberOfBlocks = 200;
        int arrivalRange = 20;
        int deadlineRange = 120;
        int minDeadline = 30;
        int realTimeRequestsChance = 10;
        int head = 0;
        int numberOfQueues = 500;

        SimulationService.runSimulation(requestsNumber, numberOfBlocks, arrivalRange, deadlineRange, minDeadline, realTimeRequestsChance, head, numberOfQueues);
    }
}
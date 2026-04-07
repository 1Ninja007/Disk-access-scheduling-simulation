import services.SimulationService;

public class Main {
    public static void main(String[] args) {
        int requestsNumber = 20;
        int numberOfBlocks = 100;
        int arrivalRange = 10;
        int deadlineRange = 120;
        int minDeadline = 30;
        int realTimeRequestsChance = 10;
        int head = 50;
        int numberQueues = 5;

        SimulationService.runSimulation(requestsNumber, numberOfBlocks, arrivalRange, deadlineRange, minDeadline, realTimeRequestsChance, head, numberQueues);
    }
}
package services;

import algorithms.realtime.FDSCAN;
import repositories.SimulationRequest;
import algorithms.CSCAN;
import algorithms.FCFS;
import algorithms.SCAN;
import algorithms.SSTF;
import algorithms.realtime.EDF;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public class SimulationService {
    public static void runSimulation(int requestsNumber, int numberOfBlocks, int arrivalRange, int deadlineRange, int minDeadline, int realTimeRequestsChance, int head, int numberQueues, int currentDirection) {
        int[] allHeadMovements = {0, 0, 0, 0, 0, 0};
        int allFdScanRequestsMissed = 0;

        for(int i = 0; i < numberQueues; i++) {
            //random
            ArrayList<SimulationRequest> requests = generateRequests(requestsNumber, numberOfBlocks, arrivalRange, deadlineRange, minDeadline, realTimeRequestsChance);

            //example
//            ArrayList<SimulationRequest> requests = exampleRequests();
//            head = 53;
//            numberOfBlocks = 200;

            ArrayList<Drive> drives = new ArrayList<>();

            drives.add(new FCFS(numberOfBlocks, head, copiedRequests(requests)));
            drives.add(new SSTF(numberOfBlocks, head, copiedRequests(requests)));
            drives.add(new SCAN(numberOfBlocks, head, copiedRequests(requests), currentDirection));
            drives.add(new CSCAN(numberOfBlocks, head, copiedRequests(requests)));
            drives.add(new EDF(numberOfBlocks, head, copiedRequests(requests), deadlineRange));
            drives.add(new FDSCAN(numberOfBlocks, head, copiedRequests(requests), currentDirection));

            for(int j = 0; j < drives.size(); j++) {
                drives.get(j).handleRequests();
                System.out.println(drives.get(j).getClass().getSimpleName() + ": " + drives.get(j).getTotalHeadMovement());
                allHeadMovements[j] += drives.get(j).getTotalHeadMovement();
            }
            allFdScanRequestsMissed += drives.get(drives.size() - 1).missed;

            System.out.println();
        }

        System.out.println("Summary:\n");

        System.out.println("FCFS: " + allHeadMovements[0] / numberQueues);
        System.out.println("SSTF: " + allHeadMovements[1] / numberQueues);
        System.out.println("SCAN: " + allHeadMovements[2] / numberQueues);
        System.out.println("C-SCAN: " + allHeadMovements[3] / numberQueues);

        System.out.println("\nWith real time requests:\n");

        System.out.println("EDF: " + allHeadMovements[4] / numberQueues);
        System.out.println("FD-SCAN: " + allHeadMovements[5] / numberQueues);
        System.out.println("\naverage FD-SCAN requests missed: " +  allFdScanRequestsMissed / numberQueues);
    }

    private static ArrayList<SimulationRequest> generateRequests(int requestsNumber, int blocksNumber, int arrivalRange, int deadlineRange, int minDeadline, int realTimeRequestsChance) {
        Random rand = new Random();
        ArrayList<SimulationRequest> requests = new ArrayList<>();

        for (int i = 0; i < requestsNumber; i++) {
            requests.add(new SimulationRequest(rand.nextInt(arrivalRange + 1), rand.nextInt(blocksNumber) + 1, 0, false));

            if(rand.nextInt(101) < realTimeRequestsChance) {
                requests.get(i).setIsRealTime(true);
                requests.get(i).setDeadline(rand.nextInt(deadlineRange) + minDeadline + requests.get(i).getArrivalTime());
            }
        }

        requests.sort(Comparator.comparingInt(SimulationRequest::getArrivalTime));

        return requests;
    }

    private static ArrayList<SimulationRequest> exampleRequests() {
        return new ArrayList<>(Arrays.asList(
                new SimulationRequest(0, 98, 0, false),
                new SimulationRequest(0, 183, 0, false),
                new SimulationRequest(0, 37, 0, false),
                new SimulationRequest(0, 122, 0, false),
                new SimulationRequest(0, 14, 0, false),
                new SimulationRequest(0, 124, 0, false),
                new SimulationRequest(0, 65, 0, false),
                new SimulationRequest(0, 67, 0, false)
        ));
    }

    private static ArrayList<SimulationRequest> copiedRequests(ArrayList<SimulationRequest> requests) {
        ArrayList<SimulationRequest> newRequests = new ArrayList<>();

        for(SimulationRequest r :  requests) {
            newRequests.add(new SimulationRequest(r));
        }

        return newRequests;
    }
}

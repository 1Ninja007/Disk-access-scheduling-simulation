package services;

import repositories.SimulationRequest;

import java.util.ArrayList;

public abstract class Drive {
    protected int numberOfBlocks;
    protected int head;
    protected int totalHeadMovement;
    protected int target;
    protected ArrayList<SimulationRequest> allRequests;
    protected ArrayList<SimulationRequest> arrivedRequests;
    protected int realTimeRequestsToHandle;
    protected int currentTime;

    public Drive(int numberOfBlocks, int head, ArrayList<SimulationRequest> requests) {
        this.numberOfBlocks = numberOfBlocks;
        this.head = head;
        this.target = head;
        this.allRequests = new ArrayList<>(requests);
        this.arrivedRequests = new ArrayList<>();
        this.totalHeadMovement = 0;
        this.realTimeRequestsToHandle = 0;
        this.currentTime = 0;
    }

    public int handleRequests() {
        while(!allRequests.isEmpty() || !arrivedRequests.isEmpty()) {
            handleCurrent();

            if(head == 1 || head == numberOfBlocks) {
                target = locateTarget();
            }

            while (!allRequests.isEmpty() && currentTime >= allRequests.getFirst().getArrivalTime()) {
                arrivedRequests.add(allRequests.getFirst());

                if (allRequests.getFirst().isRealTime()) {
                    realTimeRequestsToHandle++;
                }

                allRequests.removeFirst();
                target = locateTarget();
            }

            handleIfMet();

            if(!arrivedRequests.isEmpty() && target != -1) {
                if (target < head) {
                    head--;
                } else {
                    head++;
                }

                totalHeadMovement++;
            }

            currentTime++;

            System.out.println(head + " " + target);
        }

        return totalHeadMovement;
    }

    protected abstract int locateTarget();

    protected abstract void handleIfMet();

    protected void handleCurrent() {
        boolean handled = false;
        int idx = 0;

        while(idx < arrivedRequests.size()) {
            if(arrivedRequests.get(idx).getBlockNumber() == head) {
                if(arrivedRequests.get(idx).isRealTime()) {
                    realTimeRequestsToHandle--;
                }

                handled = true;
                arrivedRequests.remove(idx);
            }
            else {
                idx++;
            }
        }

        if(handled) {
            target = locateTarget();
        }
    }

    public int getTotalHeadMovement() {
        return totalHeadMovement;
    }
}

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
    protected boolean handleIfMet;
    public int missed = 0;

    public Drive(int numberOfBlocks, int head, ArrayList<SimulationRequest> requests) {
        this.numberOfBlocks = numberOfBlocks;
        this.head = head;
        this.target = head;
        this.allRequests = new ArrayList<>(requests);
        this.arrivedRequests = new ArrayList<>();
        this.totalHeadMovement = 0;
        this.realTimeRequestsToHandle = 0;
        this.currentTime = 0;
        this.handleIfMet = false;
    }

    public void handleRequests() {
        while(!allRequests.isEmpty() || !arrivedRequests.isEmpty()) {
            handleMet();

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

            if(handleIfMet) {
                handleMet();
            }

            if(!arrivedRequests.isEmpty() && target != -1) {
                if (target < head) {
                    head--;
                } else {
                    head++;
                }

                totalHeadMovement++;
            }

            currentTime++;
        }
    }

    protected abstract int locateTarget();

    protected void handleMet() {
        boolean handled = false;
        int idx = 0;

        while(idx < arrivedRequests.size()) {
            if(arrivedRequests.get(idx).getBlockNumber() == head) {
                arrivedRequests.get(idx).setHandled(true);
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

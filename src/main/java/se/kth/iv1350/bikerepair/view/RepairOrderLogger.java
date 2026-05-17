package se.kth.iv1350.bikerepair.view;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import se.kth.iv1350.bikerepair.model.RepairOrderObserver;
import se.kth.iv1350.bikerepair.model.RepairOrderDTO;

/**
 * Logs repair order updates to a file.
 */
 class RepairOrderLogger implements RepairOrderObserver
{
    private PrintWriter logFile;

    /**
     * Creates an instance that logs to a file.
     * @throws IOException if the log file cannot be opened.
     */
    RepairOrderLogger() throws IOException
    {
        logFile = new PrintWriter(new FileWriter("repairorder-log.txt", true), true);
    }

    /**
     * Prints the snapshot of a repair order right after it was updated on a file.
     * @param repairOrderDTO The repair order snapshot to log.
     */
    @Override
    public void stateHasChanged(RepairOrderDTO repairOrderDTO)
    {
        logFile.println("Repair order updated:");
        logFile.println(repairOrderDTO.toString());
        logFile.println("----------------------");
    }
}
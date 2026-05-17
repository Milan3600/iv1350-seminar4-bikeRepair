package se.kth.iv1350.bikerepair.view;

import se.kth.iv1350.bikerepair.model.RepairOrderObserver;
import se.kth.iv1350.bikerepair.model.RepairOrderDTO;

/**
 * Shows the snapshot of a repair order right after it has been updated
 * by printing it to <code>System.out</code>.
 */
   class RepairOrderView implements RepairOrderObserver
{
    
       /**
        * Prints the snapshot of a repair order to the console.
        * @param repairOrderDTO The repair order snapshot to print.
        */
       @Override
       public void stateHasChanged(RepairOrderDTO repairOrderDTO)
       {
            System.out.println("\n=== REPAIR ORDER UPDATED ===");
            System.out.println(repairOrderDTO);
            System.out.println("============================\n");
       }
       
}
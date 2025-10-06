package pradeepshah.SpringProject.demo.LLD.weightMachine;

import pradeepshah.SpringProject.demo.LLD.weightMachine.Adaptee.WeightMachineBabies;
import pradeepshah.SpringProject.demo.LLD.weightMachine.Adapter.WeightMachineAdapter;
import pradeepshah.SpringProject.demo.LLD.weightMachine.Adapter.WeightMachineAdapterImpl;

public class mainClass {
    public static void main(String[] args)  {
        WeightMachineAdapter weightMachineAdapter = new WeightMachineAdapterImpl(new WeightMachineBabies());
        System.out.println( "Weight in Kg: " + weightMachineAdapter.getWeightInKg());
    }
}

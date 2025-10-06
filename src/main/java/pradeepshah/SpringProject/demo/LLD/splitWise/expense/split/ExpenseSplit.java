package pradeepshah.SpringProject.demo.LLD.splitWise.expense.split;

import java.util.List;

public interface ExpenseSplit {
    public void validate(List<Split> splitList, Double totalAmount);
}

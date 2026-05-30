package Interface_Segregation_Principle;

import java.util.Arrays;
import java.util.List;

public class VegetarianMenu implements IVegetarianMenu{
    public List<String> getVegetarianItems() {
        return Arrays.asList("Vegetable Curry", "Paneer Tikka", "Salad");
    }
}

// VegetarianMenu Class: Implements the IVegetarianMenu interface and provides a list of vegetarian items.

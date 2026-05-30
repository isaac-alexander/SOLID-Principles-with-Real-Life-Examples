package Interface_Segregation_Principle;

import java.util.Arrays;
import java.util.List;

public class NonVegetarianMenu implements INonVegetarianMenu{
    public List<String> getNonVegetarianItems() {
        return Arrays.asList("Chicken Curry", "Fish Fry", "Mutton Biryani");
    }
}

// NonVegetarianMenu Class: Implements the INonVegetarianMenu interface and provides a list of non-vegetarian items.

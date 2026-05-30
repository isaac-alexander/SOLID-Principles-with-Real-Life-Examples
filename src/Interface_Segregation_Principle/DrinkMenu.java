package Interface_Segregation_Principle;

import java.util.Arrays;
import java.util.List;

public class DrinkMenu implements IDrinkMenu{
    public List<String> getDrinkItems() {
        return Arrays.asList("Water", "Soda", "Juice");
    }
}

// DrinkMenu Class: Implements the IDrinkMenu interface and provides a list of drink items.

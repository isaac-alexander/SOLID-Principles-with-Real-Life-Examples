package Interface_Segregation_Principle;

import java.util.List;

public interface IDrinkMenu {
    List<String> getDrinkItems();
}

// IDrinkMenu Interface: This interface defines a method for getting drink items, keeping it separate from food items.

package Interface_Segregation_Principle;

import java.util.List;

public interface IVegetarianMenu {
    List<String> getVegetarianItems();
}

// IVegetarianMenu Interface: This interface defines a method to get vegetarian items. It ensures that only classes implementing vegetarian menus will need to provide this functionality.

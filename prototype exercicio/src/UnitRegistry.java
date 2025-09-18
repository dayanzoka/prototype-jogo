import java.util.HashMap;
import java.util.Map;

public class UnitRegistry {
    private final Map<String, Unit> prototypes = new HashMap<>();

    public void registerUnit(String key, Unit unit) {
        prototypes.put(key, unit);
    }

    public Unit getClone(String key) {
        Unit prototype = prototypes.get(key);
        if (prototype != null) {
            return prototype.clone();
        }
        throw new IllegalArgumentException("Prototype with key '" + key + "' not found.");
    }
}
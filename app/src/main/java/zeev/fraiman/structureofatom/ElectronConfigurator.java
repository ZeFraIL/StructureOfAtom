package zeev.fraiman.structureofatom;

import java.util.LinkedHashMap;
import java.util.Map;

public class ElectronConfigurator {

    private static final String[] AUFBAU_ORDER = {
            "1s", "2s", "2p", "3s", "3p", "4s", "3d", "4p", "5s", "4d", "5p",
            "6s", "4f", "5d", "6p", "7s", "5f", "6d", "7p"
    };

    private static int getCapacity(String subshell) {
        if (subshell.contains("s")) return 2;
        if (subshell.contains("p")) return 6;
        if (subshell.contains("d")) return 10;
        if (subshell.contains("f")) return 14;
        return 0;
    }

    public static Map<String, Integer> configure(int atomicNumber) {
        Map<String, Integer> configuration = new LinkedHashMap<>();
        int electronsRemaining = atomicNumber;

        if (electronsRemaining <= 0) {
            return configuration;
        }

        for (String subshell : AUFBAU_ORDER) {
            int capacity = getCapacity(subshell);
            if (electronsRemaining > capacity) {
                configuration.put(subshell, capacity);
                electronsRemaining -= capacity;
            } else {
                configuration.put(subshell, electronsRemaining);
                electronsRemaining = 0;
                break;
            }
        }

        return configuration;
    }
}

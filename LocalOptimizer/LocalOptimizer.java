package LocalOptimizer;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class LocalOptimizer {

    public static int optimize(LinkedHashMap<Integer, String> codeSegment, Map<String, String> labels) {

        Set<Integer> labelAddresses = new HashSet<>();

        for (String labelAddress : labels.values()) 
        {
            labelAddresses.add(Integer.parseInt(labelAddress, 16));
        }

        List<Integer> addresses = new ArrayList<>(codeSegment.keySet());
        int optimizedPairs = 0;

        for (int i = 1; i + 1 < addresses.size(); i++) {
            int prevAddr  = addresses.get(i - 1);
            int storeAddr = addresses.get(i);
            int loadAddr  = addresses.get(i + 1);

            String prev  = codeSegment.get(prevAddr).toLowerCase();
            String store = codeSegment.get(storeAddr).toLowerCase();
            String load  = codeSegment.get(loadAddr).toLowerCase();

            if (!isInstruction(prev) || !isInstruction(store) || !isInstruction(load))
            {
                continue;
            }

            if (store.charAt(0) != 'e' || load.charAt(0) != 'd')
            {
                continue;
            }

            if (!store.substring(4).equals(load.substring(4)))
            {
                continue;
            }
                
            if (prev.charAt(1) != store.charAt(1) || load.charAt(1) != prev.charAt(2) || prev.charAt(0) == '0')
            {
                continue;
            } 

            if (labelAddresses.contains(storeAddr) || labelAddresses.contains(loadAddr))
            {
                continue;
            }
                
            char loadRegister = load.charAt(1);
            codeSegment.put(prevAddr, prev.charAt(0) + "" + loadRegister + prev.substring(2));
            codeSegment.put(storeAddr, "00000000");
            codeSegment.put(loadAddr, "00000000");
            optimizedPairs++;
            i++;
        }

        return optimizedPairs;
    }

    private static boolean isInstruction(String s) {
        return s != null && s.matches("[0-9a-f]{8}");
    }
}

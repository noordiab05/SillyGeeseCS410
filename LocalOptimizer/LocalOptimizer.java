
package LocalOptimizer;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class LocalOptimizer {
    public static int optimize(LinkedHashMap<Integer, String> codeSegment, Map<String, String> labels){
        Map<String, String> loadedRegisters = new LinkedHashMap<>();

        Set<Integer> labelAddresses = new HashSet<>();
        for (String labelAddress : labels.values()){
            labelAddresses.add(Integer.parseInt(labelAddress, 16));
        }
        int optimizedLoads = 0;

        for (Map.Entry<Integer, String> entry : codeSegment.entrySet()) {
            if (labelAddresses.contains(entry.getKey())) {
                loadedRegisters.clear();
            }
            String instruction = entry.getValue().toLowerCase();

            if (instruction.length() != 8 ||
                !instruction.matches("[0-9a-f]{8}")) {
                    loadedRegisters.clear();
                    continue;
            }

            String opcode = instruction.substring(0,1);
            String register = instruction.substring(1,2);
            String address = instruction.substring(4,8);

            switch (opcode) {
                case "0":
                    break;
                
                case "d":
                    if (register.equals("0") || register.equals("1") ||
                        register.equals("8") || register.equals("9")) {
                            loadedRegisters.remove(register);
                            break;
                    }

                    if (address.equals(loadedRegisters.get(register))) {
                        entry.setValue("00000000");
                        optimizedLoads++;
                    } else {
                        loadedRegisters.put(register,address);
                    } 
                    break;
                case "e":
                    loadedRegisters.entrySet().removeIf(cached -> cached.getValue().equals(address));
                    break;
                
                    case "1":
                    case "2":
                    case "3":
                    case "4":
                    case "5":
                        loadedRegisters.remove(register);
                        break;
                    
                    case "6":
                    case "7":
                    case "8":
                    case "9":
                    case "a":
                    case "b":
                    case "c":
                        loadedRegisters.clear();
                        break;
                    
                    case "f":
                        loadedRegisters.clear();
                        break;
                    default:
                        loadedRegisters.clear();
                        break;
            }
        }
        return optimizedLoads;
    }
}

package A4;

import java.util.*;

public class MacroPass2 {

    // 1. Hardcoded Tables from Pass 1 for testing
    static List<String> MDT = new ArrayList<>();
    static Map<String, Integer> MNT = new HashMap<>();

    public static void initializePass1Tables() {
        MDT.add("ADD AREG #1");
        MDT.add("ADD BREG #2");
        MDT.add("SUB AREG #2");
        MDT.add("MOVER BREG #1");
        MDT.add("MEND");
        
        MNT.put("MYMACRO", 1); 
    }

    public static void main(String[] args) {
        initializePass1Tables();

        // 2. Main Program Source Code
        String[] mainProgram = {
            "START 200",
            "READ N",
            "MYMACRO DATA1, DATA2", // MACRO CALL
            "PRINT N",
            "END"
        };

        System.out.println("--- EXPANDED SOURCE CODE ---\n");

        for (String line : mainProgram) {
            // Safely get the first word (Macro Name or Instruction)
            String firstWord = line.trim().split("\\s+")[0];

            // 3. Is this a Macro Call?
            if (MNT.containsKey(firstWord)) {
                
                // --- THE ROBUST FIX ---
                // Get everything AFTER the macro name and split by comma
                String argString = line.substring(line.indexOf(firstWord) + firstWord.length()).trim();
                String[] actualArgs = argString.split(",");
                
                // Clean up any extra spaces around arguments
                for (int i = 0; i < actualArgs.length; i++) {
                    actualArgs[i] = actualArgs[i].trim();
                }
                // ----------------------

                // Start reading MDT (subtract 1 for 0-indexing)
                int mdtPtr = MNT.get(firstWord) - 1; 

                // 4. Expansion Loop
                while (true) {
                    String mdtLine = MDT.get(mdtPtr);
                    
                    if (mdtLine.equals("MEND")) break;

                    // 5. Swap out #1, #2 with Actual Arguments
                    String expandedLine = mdtLine;
                    for (int i = 0; i < actualArgs.length; i++) {
                        String dummyIndicator = "#" + (i + 1); // e.g., "#1"
                        expandedLine = expandedLine.replace(dummyIndicator, actualArgs[i]);
                    }

                    // Print the expanded line
                    System.out.println("+\t" + expandedLine);
                    mdtPtr++;
                }

            } else {
                // Normal instruction, just print it directly
                System.out.println("\t" + line);
            }
        }
    }
} 


package A3;

import java.util.*;
import java.io.*;

public class MacroPass1 {
    // Data Structures MNT, MDT, ALA
    static List<String> MDT = new ArrayList<>();
    static Map<String, Integer> MNT = new LinkedHashMap<>();
    static List<String> ALA = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        // Read input file
        BufferedReader br = new BufferedReader(new FileReader("input.txt"));
        String line;
        boolean inMacro = false;
        int mdtPtr = 1;

        // Process each line of input code
        while((line = br.readLine()) != null) {
            String[] words = line.trim().split("\\s+");

            // Check for MACRO Start
            if (words[0].equalsIgnoreCase("MACRO")) {
                inMacro = true;
                continue;
            }

            if (inMacro) {
                // If single word and not MEND, it's macro name
                if (words.length == 1 && !words[0].equalsIgnoreCase("MEND")) {
                    MNT.put(words[0], mdtPtr);
                    continue;
                }

                // if we hit MEND, end the macro definition
                if (words[0].equalsIgnoreCase("MEND")) {
                    MDT.add("MEND");
                    mdtPtr++;
                    inMacro = false;
                    continue;
                }

                // Process macro definition lines
                StringBuilder mdtLine =  new StringBuilder();
                
                for (String word : words) {
                    // dummy argument handling
                    if (word.startsWith("&")){
                        if (ALA.contains(word)) {
                            // if already in ALA, use #index
                            int index = ALA.indexOf(word) + 1;
                            mdtLine.append("#").append(index).append(" ");
                        }
                        else {
                            // First time seeing it! Keep as-is, then add to ALA
                            mdtLine.append(word).append(" ");
                            ALA.add(word);
                        }
                    }
                    else {
                            // Normal instruction word (like ADD, AREG)
                            mdtLine.append(word).append(" ");
                        }
                }

                // Add processed line to MDT
                MDT.add(mdtLine.toString().trim());
                mdtPtr++;
            }
        }

        System.out.println("--- MDT ---");
        for(int i = 0; i < MDT.size(); i++) {
            System.out.println((i+1) + " | " + MDT.get(i));
        }

        System.out.println("--- MNT ---");
        for(Map.Entry<String, Integer> entry : MNT.entrySet()) {
            System.out.println(entry.getKey() + " | " + entry.getValue());
        }

        System.out.println("--- ALA ---");
        for(int i=0; i < ALA.size(); i++) {
            System.out.println((i+1) + " | " + ALA.get(i));
        }

        br.close();
    }
}

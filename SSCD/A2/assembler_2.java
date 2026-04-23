package A2;

import java.util.*;
import java.io.*;

public class assembler_2 {
    
    static HashMap<String, String> symtab = new HashMap<>();

    public static void main(String[] args) {
        // 1. Read the symbol table from symtab.txt
        try(BufferedReader symReader = new BufferedReader(new FileReader("symtab.txt"))) {
            String symline;
            while((symline = symReader.readLine()) != null) {
                String[] parts = symline.trim().split("\\s+");
                if(parts.length == 2) {
                    symtab.put(parts[0], parts[1]);
                }
            }
            symReader.close();

            //2. Read the Intermediate code(IC.txt) and Write machine code(machine_code.txt)
            BufferedReader icReader = new BufferedReader(new FileReader("IC.txt"));
            BufferedWriter mcWriter = new BufferedWriter(new FileWriter("machine_code.txt"));
            String icline;

            //3. Process each line of the intermediate code
            while((icline = icReader.readLine()) != null) {
                String[] words = icline.trim().split("\\s+");

                //Skip empty lines
                if (words.length == 0) continue;

                String LC = words[0];
                String opcodeField = words[1];

                // Skip assembler directives (AD) and DS (DL,02)
                if(opcodeField.contains("AD")) continue;
                if(opcodeField.contains("DL,02")) continue;

                // Process DL,01. Write the constant value directly to machine code
                if(opcodeField.contains("DL,01")) {
                    String constant = words[2].replaceAll("[^0-9]", "");
                    mcWriter.write(LC + "\t\t00\t0\t" + constant + "\n");
                }

                // Process IS
                if(opcodeField.contains("IS")) {
                    String opcode = opcodeField.replaceAll("[^0-9]", "");
                    String reg = words[2].replaceAll("[^0-9]", "");

                    String numKey = "";
                    if (words.length > 3) {
                        // Extract symbol/constant (e.g., from "(S,B)" get "B")
                        String operand = words[3].substring(3, words[3].length()-1);
                        if (words[3].contains("S")) {
                        numKey = symtab.getOrDefault(operand, "000");
                        }
                        else if(words[3].contains("C,")){
                            numKey = String.format("%03d" , Integer.parseInt(operand)); // Extract constant value
                        }
                    }

                    mcWriter.write(LC + "\t\t" + opcode + "\t" + reg + "\t" + numKey + "\n");
                }

            }

            icReader.close();
            mcWriter.close();
            System.out.println("Pass 2 completed. Machine code generated in machine_code.txt");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

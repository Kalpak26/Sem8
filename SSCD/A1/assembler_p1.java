package A1;

import java.util.*;
import java.io.*;

public class assembler_p1{
    
    static HashMap<String, String> OPTAB = new HashMap<>();
    static HashMap<String, Integer> REGTAB = new HashMap<>();
    static HashMap<String, Integer> SYMTAB = new HashMap<>();
    static int symIndex = 1;

    public static void initializeTables(){
        //OPTAB
        OPTAB.put("START", "AD,01");
        OPTAB.put("END","AD,02");
        OPTAB.put("MOV", "IS,01");
        OPTAB.put("ADD", "IS,02");
        OPTAB.put("SUB", "IS,03");
        OPTAB.put("DC", "DL,01");
        OPTAB.put("DS", "DL,02");
        //REGTAB
        REGTAB.put("AREG", 1);
        REGTAB.put("BREG", 2);
        REGTAB.put("CREG", 3);
        REGTAB.put("DREG", 4);
    }

    public static void main(String[] args) {
        initializeTables();
        int LC = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("A1/input.txt"));
             BufferedWriter bw = new BufferedWriter(new FileWriter("A1/IC.txt"))){
             String line;

             //Main Pass 1 loop
             while((line = br.readLine()) != null){
                String[] words = line.trim().split("\\s+");
                if(words.length == 0 || words[0].isEmpty()) continue; // Skip empty lines

                int wordIndex = 0;
                String label = "";
                String mnemonic = "";

                // 1. Check first word for label
                if(!OPTAB.containsKey(words[0]) && !REGTAB.containsKey(words[0])) {
                    label = words[0];
                    // Add to SYMTAB with current LC
                    SYMTAB.put(label, LC);
                    
                    wordIndex++;
                }
                // Skip if we ran out of words on this line
                if(wordIndex >= words.length) continue;

                mnemonic = words[wordIndex];
                
                //2. Process START directive
                if(mnemonic.equals("START")) {
                    LC = Integer.parseInt(words[wordIndex + 1]);
                    bw.write("-\t(" + OPTAB.get(mnemonic) + ")\t(C," + LC + ")\n");
                    continue; 
                }

                //3. Process END directive
                if(mnemonic.equals("END")) {
                    bw.write("-\t(" + OPTAB.get(mnemonic) + ")\n");
                    break;
                }

                //4. Generate Intermediate Code for other instructions
                // Using StringBuilder for efficient string concatenation as we later need to append more info for operands
                StringBuilder icline = new StringBuilder();
                icline.append(LC).append("\t(").append(OPTAB.get(mnemonic)).append(")\t");

                //5. Handle operands and Update LC
                wordIndex++;
                while(wordIndex < words.length) {
                    String operand  = words[wordIndex];
                    // register operand
                    if(REGTAB.containsKey(operand)) {
                        icline.append("(").append(REGTAB.get(operand)).append(")\t");
                    }
                    // Declare Storage operand (jump LC given size)
                    else if(mnemonic.equals("DS")) {
                        int size = Integer.parseInt(operand);
                        LC += size;
                        icline.append("(C,").append(size).append(")\t");
                    }
                    // Declare constant operand
                    else if(mnemonic .equals("DC")) {
                        icline.append("(C,").append(operand).append(")\n");
                    }
                    // Symbolic operand (check if it's already in SYMTAB, if not add it with dummy address -1)
                    else {
                        if(!SYMTAB.containsKey(operand)) {
                            SYMTAB.put(operand, -1);
                        }
                        icline.append("(S,").append(SYMTAB.get(operand)).append(")\t");
                    }
                    wordIndex++;
                }
                bw.write(icline.toString().trim() + "\n");
                LC++;

                System.out.println("Pass 1 Complete. Check ic.txt and SYMTAB.");
                System.out.println("Final SYMTAB: " + SYMTAB);
             }
             
             } catch (IOException e){
                e.printStackTrace();
             }
    }
}
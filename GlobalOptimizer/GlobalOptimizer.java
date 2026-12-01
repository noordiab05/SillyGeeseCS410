package GlobalOptimizer;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;


public class GlobalOptimizer {
    static Path inputFile = Path.of("phase2", "Atoms.txt");
    static Path outputFile = Path.of("globaloptimizer", "GlobalOptimizer.txt");

    static List<String> lines;

    static List<String> optimized_atoms = new ArrayList<>();
    public static void main(String[] args) {
        try {
            lines = Files.readAllLines(inputFile);
        }
        catch(IOException e)
        {
            System.out.println("Couldn't read input file: " + e);
            return;
        }

        try {
            // overwrite output files to make them empty
            Files.writeString(outputFile, "");
            
        }
        catch(IOException e)
        {
            System.out.println("Couldn't write to output file.");
            System.exit(0);
        }

        GlobalOptimizer();

    }

    static void GlobalOptimizer(){

        

        for(var line: lines)
        {
            String[] pieces = line.substring(1, line.length() - 1).split(",");
            String operation = pieces[0];

            String place4 = "";

            if(!operation.equals("LBL") || !operation.equals("JMP"))
            {
                optimized_atoms.add(line);
            }
            else
            {
                place4 = pieces[5];
                String revised_place4 = place4.substring(0, place4.length()-1);

                if(!revised_place4.equals("exit"))
                {
                    optimized_atoms.add(line);
                }
            }
        }


        //then write it in the file!!
        optimized_atoms.forEach((atom_line)->{
            try {
                Files.writeString(outputFile, atom_line, StandardOpenOption.APPEND );
                
            } catch (Exception e) {
                System.out.println("Couldn't write to output files.");
                System.exit(0);
            }
        });
    }

}



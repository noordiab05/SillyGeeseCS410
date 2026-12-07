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
        if (args.length >= 1)
		    inputFile = Path.of(args[0]);
        if (args.length >= 2)
		    outputFile = Path.of(args[1]);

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

        String [] exit_to_remove = new String [10];
        int exit_index = 0;
        String prev_operation = "";
        for(var line: lines)
        {
            String[] pieces = line.substring(1, line.length() - 1).split(",");
            String operation = pieces[0];

            String exit_name = "";

              
            if(prev_operation.equals("JMP") && operation.equals("JMP"))
            {
                //get the exit name: ex --> exit1, exit2, etc...
                exit_name = pieces[5];

                //add it to the list of exits
                exit_to_remove[exit_index] = exit_name;

                //increment the exit index
                exit_index++;

                //don't add this JMP to the atoms!

                
            }
            else if(operation.equals("LBL"))
            {
                boolean exit_name_found = false;

                //get the exit name in the LBL
                String possible_exit_name = pieces [5];

                //check if we must remove this exit name from the atoms
                for(int i = 0; i<exit_index; i++)
                {
                    if(exit_to_remove[i].equals(possible_exit_name))
                    {
                        exit_name_found = true;
                        break;
                    }
                }

                //if the exit name isn't found, add it to the list
                if(!exit_name_found)
                {
                    optimized_atoms.add(line);
                }
            }
            else
            {
                //add all other atoms to the list as usual
                optimized_atoms.add(line);
            }

            //set the prev operation to this operation


            prev_operation = operation;
            // if(!operation.equals("LBL") || !operation.equals("JMP"))
            // {
            //     optimized_atoms.add(line);
            // }
            // else
            // {
            //     place4 = pieces[5];
            //     String revised_place4 = place4.substring(0, place4.length()-1);

            //     if(!revised_place4.equals("exit"))
            //     {
            //         optimized_atoms.add(line);
            //     }

            //     optimized_atoms.add(line);
            // }
        }


        //then write it in the file!!
        optimized_atoms.forEach((atom_line)->{
            try {
                Files.writeString(outputFile, atom_line + "\n", StandardOpenOption.APPEND );
                
            } catch (Exception e) {
                System.out.println("Couldn't write to output files.");
                System.exit(0);
            }
        });
    }

}



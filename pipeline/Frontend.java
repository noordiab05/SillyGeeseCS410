package pipeline;

import java.nio.file.Path;

import phase1.Scanner;
import phase2.Parser;
import GlobalOptimizer.GlobalOptimizer;

public class Frontend {
    final static String BASE_DIR = Path.of("pipeline", "resources").toString();
    final static String TEMP_DIR = Path.of(BASE_DIR, "tmp").toString();
    public static void main(String[] args) {
        boolean globalOpt = false;
        String in = Path.of(BASE_DIR, "f_in.txt").toString();
        String out = Path.of(BASE_DIR, "f_out.txt").toString();

        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--global") || args[i].equals("-g"))
                globalOpt = true;
            else if ((args[i].equals("--input") || args[i].equals("-i")) && i + 1 < args.length)
                in = args[++i];
            else if ((args[i].equals("--output") || args[i].equals("-o")) && i + 1 < args.length)
                out = args[++i];
        }

        Scanner.main(new String[]{in, Path.of(TEMP_DIR, "s_out.txt").toString()});
        if (globalOpt) {
            Parser.main(new String[]{Path.of(TEMP_DIR, "s_out.txt").toString(),
                                     Path.of(TEMP_DIR, "p_out.txt").toString()});
            GlobalOptimizer.main(new String[]{Path.of(TEMP_DIR, "p_out.txt").toString(), out});
        }
        else {
            Parser.main(new String[]{Path.of(TEMP_DIR, "s_out.txt").toString(), out});
        }
    }
}

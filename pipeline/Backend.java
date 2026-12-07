package pipeline;

import java.nio.file.Path;

import phase3.CodeGenerator;

public class Backend {
    final static String BASE_DIR = Path.of("pipeline", "resources").toString();
    final static String TEMP_DIR = Path.of(BASE_DIR, "tmp").toString();
    public static void main(String[] args) {
        boolean localOpt = false;
        String in = Path.of(BASE_DIR, "f_out.txt").toString();
        String out = Path.of(BASE_DIR, "b_out.bin").toString();

        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--local") || args[i].equals("-l"))
                localOpt = true;
            else if (args[i].equals("--input") || args[i].equals("-i"))
                in = args[++i];
            else if (args[i].equals("--output") || args[i].equals("-o"))
                out = args[++i];
        }

        if (localOpt) {
            CodeGenerator.main(new String[]{in, Path.of(TEMP_DIR, "cg_out.bin").toString(),
                                            Path.of(TEMP_DIR, "cg_human_out.txt").toString()});
            // TODO: uncomment this when local optimizer is finished
            // LocalOptimizer.main(new String[]{Path.of(TEMP_DIR, "cg_out.bin").toString(), out});
        }
        else {
            CodeGenerator.main(new String[]{in, out, Path.of(TEMP_DIR, "cg_human_out.txt").toString()});
        }
    }
}

import java.nio.file.Files;
import java.nio.file.Path;
import kynarain.cn.optifineoforge.optifine.OptifineJarFixer;

/** Invoke the published version-specific fixer on one archived class. */
public final class ApplyPublishedOptifineFixer {
    private ApplyPublishedOptifineFixer() { }

    public static void main(String[] args) throws Exception {
        if (args.length != 3) {
            throw new IllegalArgumentException("entry name, source class, output class required");
        }
        byte[] original = Files.readAllBytes(Path.of(args[1]));
        byte[] fixed = OptifineJarFixer.fix(args[0], original, true);
        Files.write(Path.of(args[2]), fixed);
        System.out.println(args[0] + " " + original.length + " -> " + fixed.length);
    }
}

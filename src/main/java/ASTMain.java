import ast.ASTNode;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import java.nio.file.Path;

public class ASTMain {
    public static void main(String[] args) throws Exception {
        // 1. قراءة الملف ثم Lexer ثم Parser
        JSLexer lexer = new JSLexer(CharStreams.fromPath(Path.of(args[0])));
        JSParser parser = new JSParser(new CommonTokenStream(lexer));

        // 2. تجميع الأخطاء
        ParserMain.FriendlyErrors errors = new ParserMain.FriendlyErrors();
        lexer.removeErrorListeners();
        lexer.addErrorListener(errors);
        parser.removeErrorListeners();
        parser.addErrorListener(errors);

        ParseTree tree = parser.prog();
        if (errors.messages.isEmpty()) errors.messages.addAll(ExtraChecks.run(tree));

        // 3. إذا في أخطاء منطبعها وما منبني الشجرة
        if (!errors.messages.isEmpty()) {
            errors.messages.forEach(m -> System.out.println(m.replace("\r", "")));
            return;
        }

        // 4. بناء الشجرة وطباعتها
        ASTNode root = new ASTBuilderVisitor().visit(tree);
        System.out.println(root.prettyPrint(""));
    }
}
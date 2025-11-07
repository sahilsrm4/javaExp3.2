public class Main {
    public static void main(String[] args) {

        // Part (a)
        PartA_DI partA = new PartA_DI();
        partA.runDIExample();

        // Part (b)
        PartB_CRUD partB = new PartB_CRUD();
        partB.runCRUDExample();

        // Part (c)
        PartC_Transaction partC = new PartC_Transaction();
        partC.runTransactionExample();
    }
}

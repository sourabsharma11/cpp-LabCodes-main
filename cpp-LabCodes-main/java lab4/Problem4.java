interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class MultiFunctionPrinter implements Printable, Scannable {
    @Override
    public void print() {
        System.out.println("MultiFunctionPrinter: Printing document...");
    }

    @Override
    public void scan() {
        System.out.println("MultiFunctionPrinter: Scanning document...");
    }
}

class BasicPrinter implements Printable {
    @Override
    public void print() {
        System.out.println("BasicPrinter: Printing document...");
    }
}

public class Problem4 {
    public static void main(String[] args) {
        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        mfp.print();
        mfp.scan();

        BasicPrinter bp = new BasicPrinter();
        bp.print();
    }
}

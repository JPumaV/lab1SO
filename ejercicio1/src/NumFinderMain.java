public class NumFinderMain {

    public static void main(String[] args) {

        NumFinder nf = new NumFinder();

        nf.find(new int[]{4, 3, 2, 1, -7});

        System.out.println("Mayor: " + nf.getLargest());
        System.out.println("Menor: " + nf.getSmallest());

        System.out.println("\n--- Otro caso ---");
        NumFinder nf2 = new NumFinder();
        nf2.find(new int[]{10, 20, 5, 8});
        System.out.println("Mayor: " + nf2.getLargest());
        System.out.println("Menor: " + nf2.getSmallest());

        System.out.println("\n--- Caso null ---");
        NumFinder nf3 = new NumFinder();
        try {
            nf3.find(null);
        } catch (Exception e) {
            System.out.println("Error detectado: " + e.getMessage());
        }
    }
}
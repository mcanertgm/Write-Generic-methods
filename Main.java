/**
 *
 */
public class Main {
    public static void main(String[] args) {

        // reverse testen
        String[] worte = {"A", "B", "C"};
        GenericUtils.reverse(worte);

        for (String w : worte) {
            System.out.print(w + " ");
        }
        System.out.println();

        // sum testen
        Integer[] zahlen = {1, 2, 3};
        System.out.println(GenericUtils.sum(zahlen));
    }
}

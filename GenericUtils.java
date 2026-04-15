public class GenericUtils {

    /**
     * Dreht ein Array um (in-place, es wird kein neues Array erzeugt).
     * Das erste Element wird zum letzten, das zweite zum vorletzten usw.
     */
    public static <T> void reverse(T[] array) {

        // Falls Array leer oder null ist → nichts tun
        if (array == null || array.length <= 1) {
            return;
        }

        // Elemente von außen nach innen tauschen
        for (int i = 0; i < array.length / 2; i++) {
            T wert = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = wert;
        }
    }


    /**
     * Berechnet die Summe aller Werte im Array.
     * Funktioniert nur mit Zahlen (Unterklassen von Number).
     *
     */
    public static <T extends Number> double sum(T[] array) {

        double sum = 0;

        for (T x : array) {
            sum += x.doubleValue(); // Umwandlung in double
        }

        return sum;
    }
}
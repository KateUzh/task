import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    /**
     * Дан List ‹String› names. Удалите первую букву из каждого имени и верните отсортированный список.
     * Данное задание решите в простом блокноте или в Google-доке.
     */

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Kate", "Andrey", "Rita", "Vova");
        List<String> ames = new ArrayList<>();

        for (String name : names) {
            ames.add(name.substring(1));
        }

        ames.sort(null);
        System.out.println(ames);
    }
}
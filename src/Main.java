import java.util.Arrays;

public class Main {
    /**
     * Напишите код, с помощью которого можно разделить строку на части.
     * Код должен работать для строк любого размера и любого содержания. Размер частей вы устанавливаете самостоятельно.
     */

    public static void main(String[] args) {
        String text = "Alice was beginning to get very tired of sitting by her sister on the bank, and of having " +
                "nothing to do: once or twice she had peeped into the book her sister was reading, but it had no " +
                "pictures or conversations in it, 'and what is the use of a book,' thought Alice 'without pictures " +
                "or conversations?'";
        int partLength = 5;
        String[] intermediateResult = text.split(" ");
        int intermediateSize = intermediateResult.length;
        int resultSize = (intermediateSize + partLength - 1) / partLength;
        String[] result = new String[resultSize];
        for (int i = 0; i < resultSize; i++) {
            int start = i * partLength;
            int end = Math.min(start + partLength, intermediateSize);
            result[i] = String.join(" ", Arrays.copyOfRange(intermediateResult, start, end));
        }
        System.out.println(Arrays.toString(result));
    }
}
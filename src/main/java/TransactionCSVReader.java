import java.io.*;
import java.net.URI;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class TransactionCSVReader {
    public List<Transaction> readTransactions(String source) throws IOException {
        try (Reader reader = source.startsWith("https://") || source.startsWith("http://") ? new InputStreamReader(URI.create(source).toURL().openStream(), StandardCharsets.UTF_8) : Files.newBufferedReader(Path.of(source), StandardCharsets.UTF_8)) {
            return parse(reader);
        }
    }

    public List<Transaction> parse(Reader reader) throws IOException {
        BufferedReader br = new BufferedReader(reader);
        List<Transaction> result = new ArrayList<>();
        String line;
        int row = 0;
        while ((line = br.readLine()) != null) {
            row++;
            line = line.replace("\uFEFF", "").trim();
            if (line.isEmpty() || line.startsWith("Дата,") || line.toLowerCase(Locale.ROOT).startsWith("date,"))
                continue;
            String[] v = line.split(",", 3);
            if (v.length != 3) throw new IOException("Invalid CSV row " + row);
            try {
                result.add(new Transaction(v[0].trim(), Double.parseDouble(v[1].trim()), v[2].trim()));
            } catch (NumberFormatException e) {
                throw new IOException("Invalid amount at row " + row, e);
            }
        }
        return result;
    }
}

package org.example.receipt;

import org.example.order.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class ReceiptManager {
    public void saveReceipt(Order order) throws IOException{
        Files.createDirectories(Path.of("receipts"));

        LocalDateTime now = LocalDateTime.now();
        String timeStamp = now.format(DateTimeFormatter.ofPattern("yyyMMdd-HHmmss"));
        String fileName = timeStamp + ".txt";
        Path path = Path.of("receipts",fileName);

        String receiptDate = now.format(
                DateTimeFormatter.ofPattern("MMM d, yyyy 'at' h:mm a", java.util.Locale.US));

        Files.writeString(path,"Date: " + receiptDate + "\n" + order.getOrderDetails(), StandardOpenOption.CREATE_NEW);

        System.out.println("Receipt saved: " + path);
    }
    public List<Path> listReceipts() throws IOException{
        Path folder = Path.of("receipts");

        if (Files.notExists(folder)){
            return List.of();
        }
        try(Stream<Path> files = Files.list(folder)) {
            return files
                    .filter(path -> Files.isRegularFile(path))
                    .filter(path -> path.getFileName().toString().endsWith(".txt"))
                    .sorted(Comparator.reverseOrder())
                    .collect(Collectors.toList());

        }
    }
    public String readReceipt(Path receipt) throws IOException{
        return Files.readString(receipt);
    }
}

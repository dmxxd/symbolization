import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
      try {
          String content = Files.readString(Paths.get("24_demo.txt"));

          int maxLength = 1;
          int currentLength = 1;

          for (int i = 1; i < content.length(); i++) {

              if (content.charAt(i) != content.charAt(i - 1)) {
                  currentLength++;
                  maxLength = Math.max(maxLength, currentLength);
              } else {
                  currentLength = 1;
              }
          }
          System.out.println("Максимальное количество идущих подряд символов: " + maxLength);
      } catch (IOException ex) {
          System.out.println("Ошибка при чтении файла: " + ex.getMessage());

              }
          }
      }
import java.io.IOException;
import java.util.InputMismatchException;
import java.math.BigDecimal;
import java.util.Scanner;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class CurrencyConverter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter the currency to convert from: ");
            String convertFrom = sc.nextLine().trim().toUpperCase();
            System.out.print("Enter the currency to convert to: ");
            String convertTo = sc.nextLine().trim().toUpperCase();
            System.out.print("Enter the amount: ");
            BigDecimal amount = sc.nextBigDecimal();

            String urlString = "https://open.er-api.com/v6/latest/" + convertFrom;

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlString))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                System.out.println("Error: Request failed. HTTP status: " + response.statusCode());
                return;
            }
            BigDecimal rate = extractRate(response.body(), convertTo);
            if (rate == null) {
                System.out.println("Error: Could not find rate for " + convertTo + " in response " + response.body());
                return;
            }
            BigDecimal result = rate.multiply(amount);
            System.out.println("Result: " + result);
        } catch(InputMismatchException e) {
            System.out.println("Network Error: " + e.getMessage());
        }
        catch(IOException | InterruptedException e){
            System.out.println("Network Error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }finally {
            sc.close();
        }
}
 private static BigDecimal extractRate(String json, String currencyCode){
        Pattern pattern = Pattern.compile("\"" + Pattern.quote(currencyCode) + "\"\\s*:\\s*([0-9]+(?:\\.[0-9]+)?)");
        Matcher matcher = pattern.matcher(json);
        if(matcher.find()){
            return new BigDecimal(matcher.group(1));
        }
        return null;
 }
}

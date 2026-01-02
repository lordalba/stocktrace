package stocktrace.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;
import stocktrace.intrefaces.binance.BinanceListener;

import java.net.URI;
import java.net.http.HttpClient;

@Service
public class ApplicationManager implements CommandLineRunner {

    private BinanceListener binanceListener;

    @Autowired
    public ApplicationManager(BinanceListener binanceListener) {
        this.binanceListener = binanceListener;
    }

    @Override
    public void run(String... args) throws Exception {
        try {
            tryStartingApplication();
        } catch (Exception e) {
            System.out.println("ERROR: for a weird ass reason the whole thing crashed.. " + e.getMessage());
        }
    }

    private void tryStartingApplication() {
        System.out.println("DEBUG: Attemping to connect to Binance...");
        HttpClient client = HttpClient.newHttpClient();

        // אנחנו משתמשים ב-thenAccept במקום ב-join כדי לא לחסום את ה-Thread הראשי
        client.newWebSocketBuilder()
                .buildAsync(URI.create("wss://stream.binance.com:9443/ws/btcusdt@trade"), binanceListener)
                .thenAccept(ws -> System.out.println("DEBUG: WebSocket Handshake Successful!"))
                .exceptionally(ex -> {
                    System.out.println("DEBUG: Connection Failed: " + ex.getMessage());
                    return null;
                });

        // במקום while true - נשתמש בזה כדי שהתוכנית לא תיסגר
        // זה גורם ל-Thread הנוכחי לחכות בלי לצרוך CPU
        try {
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
    }
}

//package stocktrace.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import stocktrace.intrefaces.binance.BinanceListener;
//
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.WebSocket;
//
//@Configuration
//public class WebSocketConfig {
//
//    private final String BINANCE_URI = "wss://stream.binance.com:9443/ws/btcusdt@trade";
//
//    @Bean
//    public WebSocket BinanceWebSocket() {
//        HttpClient client = HttpClient.newHttpClient();
//
//        return client.newWebSocketBuilder()
//                .buildAsync(URI.create(BINANCE_URI), new BinanceListener())
//                .join();
//    }
//}

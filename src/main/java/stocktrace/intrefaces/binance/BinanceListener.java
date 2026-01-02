package stocktrace.intrefaces.binance;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stocktrace.logic.BinanceTradeHandler;

import java.net.http.WebSocket;
import java.util.concurrent.CompletionStage;

@Service
public class BinanceListener implements WebSocket.Listener {
    private StringBuilder buffer;
    private BinanceTradeHandler tradeHandler;

    @Autowired
    public BinanceListener(BinanceTradeHandler tradeHandler) {
        this.buffer = new StringBuilder();
        this.tradeHandler = tradeHandler;
    }

    @Override
    public void onOpen(WebSocket webSocket) {
        System.out.println("CONNECTED");
        webSocket.request(1);
    }

    @Override
    public CompletionStage<?> onText(WebSocket webSocket, CharSequence data, boolean last) {
        buffer.append(data);
        if (last) {
            String msg = buffer.toString();
            System.out.println("NEW MESSAGE: " + msg);
            buffer.setLength(0);
            tradeHandler.handleTrade(msg);
        }
        webSocket.request(1);

        return WebSocket.Listener.super.onText(webSocket, data, last);
    }

    @Override
    public CompletionStage<?> onClose(WebSocket webSocket, int statusCode, String reason) {
        System.out.println("CLOSING");

        System.out.println(String.format("Closed with status %d, and reason: %s", statusCode, reason));

        return WebSocket.Listener.super.onClose(webSocket, statusCode, reason);
    }

}
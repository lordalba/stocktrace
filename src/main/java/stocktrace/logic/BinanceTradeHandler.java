package stocktrace.logic;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stocktrace.models.BinanceTrade;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class BinanceTradeHandler implements TradeHandler<String> {

    private final ObjectMapper objectMapper;
    private final ExecutorService executor;

    @Autowired
    public BinanceTradeHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.executor = Executors.newVirtualThreadPerTaskExecutor();
    }

    @Override
    public void handleTrade(String rawTradeInfo) {
        executor.submit(() -> {
            System.out.println("Running task in a virtual thread: "
                    + Thread.currentThread().getName());
            try {
                BinanceTrade trade = objectMapper.readValue(rawTradeInfo, BinanceTrade.class);
                System.out.println("INFO: received a new Binance trade with value: " + trade.toString());
            } catch (JsonProcessingException e) {
                System.out.println("error while parsing Binance trade, rease: " + e.getMessage());
            }
        });
    }
}

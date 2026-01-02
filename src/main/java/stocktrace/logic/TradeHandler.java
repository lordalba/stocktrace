package stocktrace.logic;

public interface TradeHandler<TradeRawType> {
    void handleTrade(TradeRawType rawTradeInfo);
}

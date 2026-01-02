package stocktrace.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public record BinanceTrade(
        @JsonProperty("e") String eventType,
        @JsonProperty("E") Long eventTime,
        @JsonProperty("s") String symbol,
        @JsonProperty("p") String price,
        @JsonProperty("q") String quantity
) {}

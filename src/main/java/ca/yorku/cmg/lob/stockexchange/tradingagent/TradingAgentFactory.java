package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

public class TradingAgentFactory extends AbstractTradingAgentFactory {
    @Override
    public TradingAgent createAgent(String type, String style, Trader t, StockExchange e, NewsBoard n) {
        ITradingStrategy strategy;

        if (style.equals("Aggressive")) {
            strategy = new AggressiveTradingStrategy(t, e);
        } else {
            strategy = new ConservativeTradingStrategy(t, e);
        }

        if (type.equals("Institutional")) {
            return new TradingAgentInstitutional(t, e, n, strategy);
        } else {
            return new TradingAgentRetail(t, e, n, strategy);
        }
    }
}

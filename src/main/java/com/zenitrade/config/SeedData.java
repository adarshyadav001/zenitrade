package com.zenitrade.config;

import com.zenitrade.entity.Stock;
import com.zenitrade.repository.StockRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class SeedData {
    @Bean
    CommandLineRunner seed(StockRepository repo) {
        return args -> {
            String[][] stocks = {
                {"RELIANCE", "Reliance Industries", "Energy", "1226", "-1.2"},
                {"TCS", "Tata Consultancy Services", "IT", "2082", "-0.2"},
                {"INFY", "Infosys", "IT", "1000", "-1.4"},
                {"HDFCBANK", "HDFC Bank", "Banking", "736", "0.9"},
                {"ICICIBANK", "ICICI Bank", "Banking", "1327", "-0.6"},
                {"SBIN", "State Bank of India", "Banking", "983", "0.5"},
                {"BHARTIARTL", "Bharti Airtel", "Telecom", "1785", "-0.6"},
                {"ITC", "ITC", "FMCG", "269", "0.4"},
                {"LT", "Larsen & Toubro", "Infrastructure", "3876", "0.8"},
                {"TATAMOTORS", "Tata Motors", "Auto", "290", "-1.5"},
                {"TATASTEEL", "Tata Steel", "Metal", "188", "-0.1"},
                {"MARUTI", "Maruti Suzuki", "Auto", "12065", "0.6"},
                {"SUNPHARMA", "Sun Pharma", "Pharma", "1852", "0.1"},
                {"WIPRO", "Wipro", "IT", "164", "0.2"},
                {"HCLTECH", "HCL Technologies", "IT", "1258", "1.2"},
                {"TECHM", "Tech Mahindra", "IT", "1548", "0.3"},
                {"BAJFINANCE", "Bajaj Finance", "Finance", "997", "1.5"},
                {"AXISBANK", "Axis Bank", "Banking", "1222", "3.0"},
                {"KOTAKBANK", "Kotak Mahindra Bank", "Banking", "404", "-0.3"},
                {"ADANIENT", "Adani Enterprises", "Conglomerate", "2917", "0.6"},
                {"NTPC", "NTPC", "Energy", "327", "0"},
                {"POWERGRID", "Power Grid", "Energy", "270", "1.2"},
                {"ONGC", "ONGC", "Energy", "236", "-1.3"},
                {"HINDUNILVR", "Hindustan Unilever", "FMCG", "1943", "0.5"},
                {"ASIANPAINT", "Asian Paints", "FMCG", "2444", "2.1"},
                {"TITAN", "Titan", "Consumer", "4884", "1.1"},
                {"NESTLEIND", "Nestle India", "FMCG", "1363", "0.2"},
                {"JSWSTEEL", "JSW Steel", "Metal", "1277", "0.4"},
                {"COALINDIA", "Coal India", "Energy", "426", "1.0"},
                {"CIPLA", "Cipla", "Pharma", "1399", "0.1"},
                {"DRREDDY", "Dr. Reddy's Laboratories", "Pharma", "1296", "0.8"},
                {"EICHERMOT", "Eicher Motors", "Auto", "7215", "1.4"},
                {"GRASIM", "Grasim Industries", "Diversified", "2785", "-0.4"},
                {"HEROMOTOCO", "Hero MotoCorp", "Auto", "4665", "0.7"},
                {"HINDALCO", "Hindalco Industries", "Metal", "681", "1.1"},
                {"IOC", "Indian Oil Corporation", "Energy", "154", "-0.5"},
                {"BAJAJFINSV", "Bajaj Finserv", "Finance", "2034", "0.9"},
                {"BPCL", "Bharat Petroleum", "Energy", "349", "0.3"},
                {"ULTRACEMCO", "UltraTech Cement", "Cement", "12420", "0.6"},
                {"DIVISLAB", "Divi's Laboratories", "Pharma", "6265", "-0.2"},
                {"APOLLOHOSP", "Apollo Hospitals", "Healthcare", "7940", "1.3"},
                {"DLF", "DLF", "Real Estate", "776", "-0.7"},
                {"SIEMENS", "Siemens", "Industrial", "7840", "1.8"},
                {"BEL", "Bharat Electronics", "Defence", "287", "2.2"},
                {"HAL", "Hindustan Aeronautics", "Defence", "4580", "1.6"},
                {"TRENT", "Trent", "Retail", "7250", "2.4"},
                {"ZOMATO", "Zomato", "Consumer Internet", "248", "-1.1"},
                {"JIOFIN", "Jio Financial Services", "Finance", "301", "0.5"},
                {"INDUSINDBK", "IndusInd Bank", "Banking", "895", "-1.8"},
                {"PIDILITIND", "Pidilite Industries", "Chemicals", "2986", "0.4"}
            };

            for (String[] data : stocks) {
                if (repo.findBySymbolIgnoreCase(data[0]).isPresent()) {
                    continue;
                }

                Stock stock = new Stock();
                stock.symbol = data[0];
                stock.companyName = data[1];
                stock.sector = data[2];
                stock.currentPrice = new BigDecimal(data[3]);
                stock.previousClose = stock.currentPrice
                    .subtract(stock.currentPrice
                        .multiply(new BigDecimal(data[4]))
                        .divide(BigDecimal.valueOf(100)));
                stock.marketCap = "Large Cap";
                stock.peRatio = BigDecimal.valueOf(24.5);
                stock.roe = BigDecimal.valueOf(16.2);
                stock.dividendYield = BigDecimal.valueOf(1.1);
                repo.save(stock);
            }
        };
    }
}

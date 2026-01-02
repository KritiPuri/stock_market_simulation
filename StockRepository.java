import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * StockRepository.java
 * Concrete implementation of IStockRepository.
 * Follows OCP - open for extension, closed for modification.
 */
public class StockRepository implements IStockRepository {
    private final Map<String, Stock> stocks;

    public StockRepository() {
        this.stocks = new HashMap<>();
        initializeStocks();
    }

    @Override
    public void addStock(Stock stock) {
        if (!stockExists(stock.getSymbol())) {
            stocks.put(stock.getSymbol(), stock);
        }
    }

    @Override
    public Stock getStock(String symbol) {
        return stocks.get(symbol);
    }

    @Override
    public boolean stockExists(String symbol) {
        return stocks.containsKey(symbol);
    }

    @Override
    public Collection<Stock> getAllStocks() {
        return stocks.values();
    }

    @Override
    public void updateStockPrice(String symbol, double newPrice) {
        Stock stock = stocks.get(symbol);
        if (stock != null) {
            stock.setPrice(newPrice);
        }
    }

    private void initializeStocks() {
        // Initialize stocks from the original C++ code
        addStock(new Stock("AAPL", "Apple Inc.", 150.0));
        addStock(new Stock("GOOGL", "Alphabet Inc.", 2800.0));
        addStock(new Stock("AMZN", "Amazon Inc.", 3100.0));
        addStock(new Stock("MSFT", "Microsoft Corporation", 300.0));
        addStock(new Stock("TSLA", "Tesla Inc.", 800.0));
        addStock(new Stock("NVDA", "NVIDIA Corporation", 700.0));
        addStock(new Stock("NFLX", "Netflix Inc.", 500.0));
        addStock(new Stock("FB", "Meta Platforms Inc.", 300.0));
        addStock(new Stock("BABA", "Alibaba Group Holding Limited", 180.0));
        addStock(new Stock("T", "AT&T Inc.", 30.0));
        addStock(new Stock("BAC", "Bank of America Corporation", 40.0));
        addStock(new Stock("BA", "The Boeing Company", 200.0));
        addStock(new Stock("CAT", "Caterpillar Inc.", 150.0));
        addStock(new Stock("CVX", "Chevron Corporation", 100.0));
        addStock(new Stock("CSCO", "Cisco Systems Inc.", 50.0));
        addStock(new Stock("KO", "The Coca-Cola Company", 60.0));
        addStock(new Stock("DIS", "The Walt Disney Company", 150.0));
        addStock(new Stock("DOW", "Dow Inc.", 50.0));
        addStock(new Stock("XOM", "Exxon Mobil Corporation", 50.0));
        addStock(new Stock("GS", "The Goldman Sachs Group Inc.", 400.0));
        addStock(new Stock("HD", "The Home Depot Inc.", 300.0));
        addStock(new Stock("IBM", "International Business Machines Corporation", 120.0));
        addStock(new Stock("INTC", "Intel Corporation", 50.0));
        addStock(new Stock("JNJ", "Johnson & Johnson", 150.0));
        addStock(new Stock("JPM", "JPMorgan Chase & Co.", 150.0));
        addStock(new Stock("MCD", "McDonald's Corporation", 200.0));
        addStock(new Stock("MRK", "Merck & Co. Inc.", 80.0));
        addStock(new Stock("NKE", "NIKE Inc.", 150.0));
        addStock(new Stock("PFE", "Pfizer Inc.", 50.0));
        addStock(new Stock("PG", "The Procter & Gamble Company", 120.0));
        addStock(new Stock("CRM", "Salesforce.com Inc.", 250.0));
        addStock(new Stock("TRV", "The Travelers Companies Inc.", 150.0));
        addStock(new Stock("UTX", "Raytheon Technologies Corporation", 100.0));
        addStock(new Stock("VZ", "Verizon Communications Inc.", 50.0));
        addStock(new Stock("V", "Visa Inc.", 200.0));
        addStock(new Stock("WMT", "Walmart Inc.", 150.0));
        addStock(new Stock("ABBV", "AbbVie Inc.", 100.0));
        addStock(new Stock("ACN", "Accenture plc", 250.0));
        addStock(new Stock("ADBE", "Adobe Inc.", 300.0));
        addStock(new Stock("AMD", "Advanced Micro Devices Inc.", 100.0));
        addStock(new Stock("AON", "Aon plc", 250.0));
        addStock(new Stock("BK", "The Bank of New York Mellon Corporation", 50.0));
        addStock(new Stock("BLK", "BlackRock Inc.", 800.0));
        addStock(new Stock("CI", "Cigna Corporation", 200.0));
        addStock(new Stock("CL", "Colgate-Palmolive Company", 100.0));
        addStock(new Stock("COST", "Costco Wholesale Corporation", 400.0));
        addStock(new Stock("DHR", "Danaher Corporation", 250.0));
        addStock(new Stock("DUK", "Duke Energy Corporation", 100.0));
        addStock(new Stock("FDX", "FedEx Corporation", 250.0));
        addStock(new Stock("GOOG", "Alphabet Inc. (Class C)", 2800.0));
        addStock(new Stock("MS", "Morgan Stanley", 100.0));
        addStock(new Stock("MA", "Mastercard Incorporated", 350.0));
        addStock(new Stock("SBUX", "Starbucks Corporation", 100.0));
        addStock(new Stock("UNH", "UnitedHealth Group Incorporated", 400.0));
        addStock(new Stock("UPS", "United Parcel Service Inc.", 150.0));
        addStock(new Stock("WBA", "Walgreens Boots Alliance Inc.", 50.0));
        addStock(new Stock("XRX", "Xerox Holdings Corporation", 20.0));
        addStock(new Stock("YUM", "Yum! Brands Inc.", 120.0));
        addStock(new Stock("ZM", "Zoom Video Communications Inc.", 200.0));
        addStock(new Stock("AAP", "Advance Auto Parts Inc.", 200.0));
        addStock(new Stock("ALGN", "Align Technology Inc.", 500.0));
        addStock(new Stock("ALXN", "Alexion Pharmaceuticals Inc.", 100.0));
        addStock(new Stock("AMGN", "Amgen Inc.", 200.0));
        addStock(new Stock("ADI", "Analog Devices Inc.", 150.0));
        addStock(new Stock("ANSS", "ANSYS Inc.", 350.0));
        addStock(new Stock("AMAT", "Applied Materials Inc.", 150.0));
        addStock(new Stock("ASML", "ASML Holding NV", 700.0));
        addStock(new Stock("TEAM", "Atlassian Corporation Plc", 250.0));
        addStock(new Stock("ADSK", "Autodesk Inc.", 300.0));
        addStock(new Stock("ADP", "Automatic Data Processing Inc.", 200.0));
        addStock(new Stock("BIDU", "Baidu Inc.", 150.0));
        addStock(new Stock("BIIB", "Biogen Inc.", 200.0));
        addStock(new Stock("CDNS", "Cadence Design Systems Inc.", 150.0));
        addStock(new Stock("CDW", "CDW Corporation", 150.0));
        addStock(new Stock("CERN", "Cerner Corporation", 100.0));
        addStock(new Stock("CHKP", "Check Point Software Technologies Ltd.", 100.0));
        addStock(new Stock("CTAS", "Cintas Corporation", 300.0));
        addStock(new Stock("CTSH", "Cognizant Technology Solutions Corporation", 100.0));
        addStock(new Stock("CPRT", "Copart Inc.", 150.0));
        addStock(new Stock("CTXS", "Citrix Systems Inc.", 100.0));
        addStock(new Stock("CMCSA", "Comcast Corporation", 50.0));
        addStock(new Stock("CSX", "CSX Corporation", 100.0));
        addStock(new Stock("DXCM", "DexCom Inc.", 350.0));
        addStock(new Stock("DLTR", "Dollar Tree Inc.", 100.0));
        addStock(new Stock("EBAY", "eBay Inc.", 50.0));
        addStock(new Stock("EA", "Electronic Arts Inc.", 150.0));
        addStock(new Stock("EXC", "Exelon Corporation", 50.0));
        addStock(new Stock("FAST", "Fastenal Company", 50.0));
        addStock(new Stock("FISV", "Fiserv Inc.", 150.0));
        addStock(new Stock("FOX", "Fox Corporation", 50.0));
        addStock(new Stock("GILD", "Gilead Sciences Inc.", 50.0));
        addStock(new Stock("HAS", "Hasbro Inc.", 100.0));
        addStock(new Stock("HOLX", "Hologic Inc.", 150.0));
        addStock(new Stock("HON", "Honeywell International Inc.", 200.0));
        addStock(new Stock("IDXX", "IDEXX Laboratories Inc.", 500.0));
        addStock(new Stock("ILMN", "Illumina Inc.", 400.0));
        addStock(new Stock("INCY", "Incyte Corporation", 100.0));
        addStock(new Stock("ISRG", "Intuitive Surgical Inc.", 800.0));
        addStock(new Stock("INTU", "Intuit Inc.", 400.0));
        addStock(new Stock("JBHT", "J.B. Hunt Transport Services Inc.", 150.0));
        addStock(new Stock("KDP", "Keurig Dr Pepper Inc.", 30.0));
        addStock(new Stock("KHC", "The Kraft Heinz Company", 40.0));
        addStock(new Stock("KLAC", "KLA Corporation", 300.0));
        addStock(new Stock("KMB", "Kimberly-Clark Corporation", 120.0));
        addStock(new Stock("LRCX", "Lam Research Corporation", 400.0));
        addStock(new Stock("LHX", "L3Harris Technologies Inc.", 200.0));
        addStock(new Stock("LW", "Lamb Weston Holdings Inc.", 100.0));
        addStock(new Stock("LVS", "Las Vegas Sands Corp.", 50.0));
        addStock(new Stock("LULU", "Lululemon Athletica Inc.", 300.0));
        addStock(new Stock("MAR", "Marriott International Inc.", 150.0));
        addStock(new Stock("MRVL", "Marvell Technology Group Ltd.", 50.0));
        addStock(new Stock("MAA", "Mid-America Apartment Communities Inc.", 100.0));
        addStock(new Stock("MRNA", "Moderna Inc.", 300.0));
        addStock(new Stock("MNST", "Monster Beverage Corporation", 80.0));
        addStock(new Stock("MCO", "Moody's Corporation", 200.0));
        addStock(new Stock("MOS", "The Mosaic Company", 30.0));
        addStock(new Stock("NTAP", "NetApp Inc.", 100.0));
        addStock(new Stock("NTES", "NetEase Inc.", 150.0));
        addStock(new Stock("NWL", "Newell Brands Inc.", 20.0));
        addStock(new Stock("NEM", "Newmont Corporation", 50.0));
        addStock(new Stock("NUE", "Nucor Corporation", 100.0));
        addStock(new Stock("NVCR", "Novocure Limited", 150.0));
        addStock(new Stock("NXPI", "NXP Semiconductors NV", 200.0));
        addStock(new Stock("ORLY", "O'Reilly Automotive Inc.", 500.0));
        addStock(new Stock("OTIS", "Otis Worldwide Corporation", 100.0));
        addStock(new Stock("OXY", "Occidental Petroleum Corporation", 50.0));
        addStock(new Stock("ODFL", "Old Dominion Freight Line Inc.", 200.0));
        addStock(new Stock("OMC", "Omnicom Group Inc.", 100.0));
        addStock(new Stock("OKE", "ONEOK Inc.", 50.0));
        addStock(new Stock("ORCL", "Oracle Corporation", 100.0));
        addStock(new Stock("PAYX", "Paychex Inc.", 100.0));
        addStock(new Stock("PYPL", "PayPal Holdings Inc.", 200.0));
        addStock(new Stock("PENN", "Penn National Gaming Inc.", 50.0));
        addStock(new Stock("PFG", "Principal Financial Group Inc.", 70.0));
        addStock(new Stock("PKG", "Packaging Corporation of America", 100.0));
        addStock(new Stock("PPL", "PPL Corporation", 30.0));
        addStock(new Stock("PNC", "The PNC Financial Services Group Inc.", 150.0));
        addStock(new Stock("PNW", "Pinnacle West Capital Corporation", 80.0));
        addStock(new Stock("PPG", "PPG Industries Inc.", 120.0));
        addStock(new Stock("PGR", "The Progressive Corporation", 90.0));
        addStock(new Stock("PLD", "Prologis Inc.", 150.0));
        addStock(new Stock("PHM", "PulteGroup Inc.", 50.0));
        addStock(new Stock("PVH", "PVH Corp.", 100.0));
        addStock(new Stock("QRVO", "Qorvo Inc.", 150.0));
        addStock(new Stock("PWR", "Quanta Services Inc.", 80.0));
        addStock(new Stock("QCOM", "QUALCOMM Incorporated", 150.0));
        addStock(new Stock("DGX", "Quest Diagnostics Incorporated", 100.0));
        addStock(new Stock("RL", "Ralph Lauren Corporation", 100.0));
        addStock(new Stock("RJF", "Raymond James Financial Inc.", 100.0));
        addStock(new Stock("RTX", "Raytheon Technologies Corporation", 100.0));
        addStock(new Stock("REG", "Regency Centers Corporation", 70.0));
        addStock(new Stock("REGN", "Regeneron Pharmaceuticals Inc.", 500.0));
        addStock(new Stock("RF", "Regions Financial Corporation", 30.0));
        addStock(new Stock("RSG", "Republic Services Inc.", 100.0));
        addStock(new Stock("RMD", "ResMed Inc.", 200.0));
        addStock(new Stock("RHI", "Robert Half International Inc.", 70.0));
        addStock(new Stock("ROK", "Rockwell Automation Inc.", 200.0));
        addStock(new Stock("ROL", "Rollins Inc.", 50.0));
        addStock(new Stock("ROP", "Roper Technologies Inc.", 400.0));
        addStock(new Stock("ROST", "Ross Stores Inc.", 100.0));
        addStock(new Stock("RCL", "Royal Caribbean Group", 80.0));
        addStock(new Stock("SPGI", "S&P Global Inc.", 400.0));
        addStock(new Stock("SBAC", "SBA Communications Corporation", 300.0));
        addStock(new Stock("STX", "Seagate Technology Holdings plc", 80.0));
        addStock(new Stock("SEE", "Sealed Air Corporation", 50.0));
        addStock(new Stock("SRE", "Sempra Energy", 150.0));
        addStock(new Stock("NOW", "ServiceNow Inc.", 400.0));
        addStock(new Stock("SHW", "The Sherwin-Williams Company", 300.0));
        addStock(new Stock("SPG", "Simon Property Group Inc.", 100.0));
        addStock(new Stock("SWKS", "Skyworks Solutions Inc.", 150.0));
        addStock(new Stock("SNA", "Snap-on Incorporated", 150.0));
        addStock(new Stock("SO", "The Southern Company", 60.0));
        addStock(new Stock("LUV", "Southwest Airlines Co.", 50.0));
        addStock(new Stock("SWK", "Stanley Black & Decker Inc.", 150.0));
        addStock(new Stock("STT", "State Street Corporation", 100.0));
        addStock(new Stock("STE", "Steris plc", 150.0));
        addStock(new Stock("SYK", "Stryker Corporation", 200.0));
        addStock(new Stock("SIVB", "SVB Financial Group", 500.0));
        addStock(new Stock("SYF", "Synchrony Financial", 30.0));
        addStock(new Stock("SNPS", "Synopsys Inc.", 200.0));
        addStock(new Stock("SYY", "Sysco Corporation", 80.0));
        addStock(new Stock("TMUS", "T-Mobile US Inc.", 100.0));
        addStock(new Stock("TROW", "T. Rowe Price Group Inc.", 150.0));
        addStock(new Stock("TTWO", "Take-Two Interactive Software Inc.", 150.0));
        addStock(new Stock("TPR", "Tapestry Inc.", 50.0));
        addStock(new Stock("TGT", "Target Corporation", 150.0));
        addStock(new Stock("TEL", "TE Connectivity Ltd.", 100.0));
        addStock(new Stock("TDY", "Teledyne Technologies Incorporated", 400.0));
        addStock(new Stock("TFX", "Teleflex Incorporated", 350.0));
        addStock(new Stock("TER", "Teradyne Inc.", 150.0));
        addStock(new Stock("TXN", "Texas Instruments Incorporated", 150.0));
        addStock(new Stock("TXT", "Textron Inc.", 50.0));
        addStock(new Stock("TMO", "Thermo Fisher Scientific Inc.", 500.0));
        addStock(new Stock("TJX", "The TJX Companies Inc.", 100.0));
        addStock(new Stock("TSCO", "Tractor Supply Company", 150.0));
        addStock(new Stock("TT", "Trane Technologies plc", 150.0));
        addStock(new Stock("TDG", "TransDigm Group Incorporated", 500.0));
        addStock(new Stock("TFC", "Truist Financial Corporation", 50.0));
        addStock(new Stock("TWTR", "Twitter Inc.", 50.0));
        addStock(new Stock("TYL", "Tyler Technologies Inc.", 400.0));
        addStock(new Stock("TSN", "Tyson Foods Inc.", 80.0));
        addStock(new Stock("USB", "U.S. Bancorp", 50.0));
        addStock(new Stock("UDR", "UDR Inc.", 40.0));
        addStock(new Stock("ULTA", "Ulta Beauty Inc.", 300.0));
        addStock(new Stock("UAA", "Under Armour Inc.", 20.0));
        addStock(new Stock("UNP", "Union Pacific Corporation", 200.0));
        addStock(new Stock("UAL", "United Airlines Holdings Inc.", 50.0));
        addStock(new Stock("URI", "United Rentals Inc.", 200.0));
        addStock(new Stock("UHS", "Universal Health Services Inc.", 100.0));
        addStock(new Stock("UNM", "Unum Group", 30.0));
        addStock(new Stock("VLO", "Valero Energy Corporation", 60.0));
        addStock(new Stock("VTR", "Ventas Inc.", 40.0));
        addStock(new Stock("VRSN", "VeriSign Inc.", 200.0));
        addStock(new Stock("VRSK", "Verisk Analytics Inc.", 200.0));
        addStock(new Stock("VRTX", "Vertex Pharmaceuticals Incorporated", 250.0));
        addStock(new Stock("VFC", "VF Corporation", 100.0));
        addStock(new Stock("VIAC", "ViacomCBS Inc.", 50.0));
        addStock(new Stock("VTRS", "Viatris Inc.", 20.0));
        addStock(new Stock("VNO", "Vornado Realty Trust", 40.0));
        addStock(new Stock("VMC", "Vulcan Materials Company", 150.0));
        addStock(new Stock("WRB", "W. R. Berkley Corporation", 70.0));
        addStock(new Stock("WAB", "Westinghouse Air Brake Technologies Corporation", 80.0));
        addStock(new Stock("WM", "Waste Management Inc.", 100.0));
        addStock(new Stock("WAT", "Waters Corporation", 200.0));
        addStock(new Stock("WEC", "WEC Energy Group Inc.", 80.0));
        addStock(new Stock("WFC", "Wells Fargo & Company", 40.0));
        addStock(new Stock("WST", "West Pharmaceutical Services Inc.", 250.0));
        addStock(new Stock("WDC", "Western Digital Corporation", 40.0));
        addStock(new Stock("WU", "Western Union Company", 20.0));
        addStock(new Stock("WRK", "WestRock Company", 50.0));
        addStock(new Stock("WY", "Weyerhaeuser Company", 30.0));
        addStock(new Stock("WHR", "Whirlpool Corporation", 150.0));
        addStock(new Stock("WMB", "The Williams Companies Inc.", 20.0));
        addStock(new Stock("WLTW", "Willis Towers Watson Public Limited Company", 200.0));
        addStock(new Stock("WYNN", "Wynn Resorts Limited", 100.0));
        addStock(new Stock("XEL", "Xcel Energy Inc.", 60.0));
        addStock(new Stock("XLNX", "Xilinx Inc.", 150.0));
        addStock(new Stock("XYL", "Xylem Inc.", 100.0));
        addStock(new Stock("ZBRA", "Zebra Technologies Corporation", 300.0));
        addStock(new Stock("ZBH", "Zimmer Biomet Holdings Inc.", 150.0));
        addStock(new Stock("ZION", "Zions Bancorporation N.A.", 50.0));
        addStock(new Stock("ZTS", "Zoetis Inc.", 200.0));
    }
}

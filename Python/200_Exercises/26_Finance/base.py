#Run "pip install yfinance" in a terminal
import yfinance as yf

tickers = ["RBLX", "AVIR", "AVNS", "AVNT", "AVNW", "AVO", "AVPT", "AVR", "AVT", "AVTR"]

for t in tickers:
    stock = yf.Ticker(t)
    info = stock.fast_info
    name = info["long_name"]
    price = info["last_price"]

    print(name)
    print(t, "Current Price:", price)
    print("---------------------")

user_ticker = input("Enter a ticker symbol: ")
user_stock = yf.Ticker(user_ticker)
user_info = user_stock.fast_info
user_name = user_info["long_name"]
user_price = user_info["last_price"]

print(user_name)
print(user_ticker, "Current Price:", user_price)
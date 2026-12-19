def currency =  out.CustomerID?.CustomerCurrency ?: "USD"

if( !(currency in ["USD", "EUR"] )){
    return "USD"
}

return currency
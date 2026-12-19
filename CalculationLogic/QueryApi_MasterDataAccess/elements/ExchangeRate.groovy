def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()
def targetDate = api.targetDate()
def currencyFrom = 'USD'
def currencyTo = 'EUR'

def t1 = qapi.tables().companyParameterRows("ExchangeRate")

def results = qapi.source(t1, [t1.FromCurrency, t1.ToCurrency, t1.ValidFrom, t1.ValidTo, t1.ExchangeRate],
        exprs.and(
                t1.FromCurrency.equal(currencyFrom),
                t1.ToCurrency.equal(currencyTo),
                t1.ValidFrom.lessOrEqual(targetDate),
                t1.ValidTo.greaterOrEqual(targetDate)
        )
)
        .stream { it.collect { it } }

return results.find()?.ExchangeRate.setScale(2, RoundingMode.HALF_UP)
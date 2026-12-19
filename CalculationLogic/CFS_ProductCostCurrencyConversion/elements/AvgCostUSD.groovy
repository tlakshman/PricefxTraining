def cost = api.currentItem().attribute1

def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()
def targetDate = api.targetDate()

def t1 = qapi.tables().companyParameterRows("ExchangeRate")

def result =  qapi.source(t1, [t1.FromCurrency, t1.ToCurrency, t1.ValidFrom, t1.ExchangeRate],
        exprs.and(
                t1.FromCurrency.equal("EUR"),
                t1.ToCurrency.equal("USD"),
                t1.ValidFrom.lessOrEqual(targetDate)
        )
)
        .sortBy { cols -> [
                order.descNullsFirst(cols.ValidFrom)
        ] }
        .stream {it.collect { it } }

def exchgRate = result?.find()?.ExchangeRate
api.trace("Cost", cost)
api.trace("ExchangeRate", exchgRate)
return (cost != null && exchgRate != null) ? cost * exchgRate : null
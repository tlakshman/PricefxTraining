def sku = 'MB-0003'
def currency = 'EUR'
def targetDate = api.targetDate()

def qapi = api.queryApi()
def exprs = qapi.exprs()
def orders = qapi.orders()

def t1 = qapi.tables().productExtensionRows("ListPrice")

def results = qapi.source(t1, [t1.sku(), t1.ValidFrom, t1.ListPrice, t1.Currency],
                            exprs.and(
                                    t1.ValidFrom.lessOrEqual(targetDate),
                                    t1.sku().equal(sku),
                                    t1.Currency.equal(currency)
                            ))
                            .sortBy{cols ->
                                [orders.descNullsFirst(cols.ValidFrom)]
                            }
                            .stream{it.collect{it}}

return results?.find()?.ListPrice
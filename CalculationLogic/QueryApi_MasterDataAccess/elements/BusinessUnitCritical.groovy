def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()

def t1 = qapi.tables().companyParameterRows("PriceStrategy")

def results = qapi.source(t1, [t1.key1(), t1.CriticalAlert])
        .sortBy { cols -> [
                order.descNullsFirst(cols.CriticalAlert)
        ] }
        .stream { it.collect { it } }

return results.find().key1
def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()

def t1 = qapi.tables().companyParameterRows("PriceStrategy")
def results = [:]

qapi.source(t1, [t1.key1(), t1.CriticalAlert, t1.RedAlert])
        .filter { cols ->
            exprs.and(
                    cols.key1.equal("Meals"),
                    exprs.or(
                            cols.RedAlert.notEqual(0),
                            cols.CriticalAlert.notEqual(0))
            )
        }
        .stream { it.each {row ->

            results << ["CriticalAlert" : row.CriticalAlert]
            results << ["RedAlert" : row.RedAlert]
        }}

return results
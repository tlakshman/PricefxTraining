def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()
def sku = api.product("sku")
def targetDate = api.targetDate()

def t1 = qapi.tables().productExtensionRows("ListPrice")
def t2 = qapi.tables().companyParameterRows("TaxAdj")

def results =  qapi.source(t1, [t1.sku(), t1.ValidFrom, t1.ListPrice],
        exprs.and(
                t1.sku().equal(sku),
                t1.Currency.equal(out.Currency),
                t1.ValidFrom.lessOrEqual(targetDate)
        )
)
        .leftOuterJoin(t2, { cols -> [t2.value().as("TaxAdjPct")]},
                { cols ->
                    exprs.and(
                            t2.key1().equal(out.Region)
                    )
                }
        )
        .sortBy{ cols -> [order.descNullsFirst(cols.ValidFrom)]}
        .stream { it.collect { it } }

return results?.find() ?: ["sku" : "", "ValidFrom" : "", "ListPrice" : 0.0, "TaxAdjPct" : 0.0]
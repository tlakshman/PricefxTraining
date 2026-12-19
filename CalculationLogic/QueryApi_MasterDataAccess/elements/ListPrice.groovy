def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()
def targetDate = api.targetDate()
def product = api.product("sku")

def t1 = qapi.tables().productExtensionRows("ListPrice")

def results = qapi.source(t1, [t1.sku(), t1.ValidFrom, t1.ListPrice],
        exprs.and(
                t1.sku().equal(product),
                t1.ValidFrom.lessOrEqual(targetDate),
                t1.Currency.equal("USD")
        )
)
        .sortBy{ cols -> [order.descNullsFirst(cols.ValidFrom)]}
        .stream { it.collect { it } }

return results.find()?.ListPrice.setScale(2, RoundingMode.HALF_UP)

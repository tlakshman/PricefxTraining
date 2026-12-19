def productSku = api.currentItem("sku")
def targetDate = api.targetDate()
def currency = "EUR"
def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()

def t1 = qapi.tables().products()
def t2 = qapi.tables().productExtensionRows("ListPrice")

def results = qapi.source(t1, [t1.sku(), t1.ProductGroup, t1.label()])
                            .innerJoin(t2, {cols -> [t2.ValidFrom, t2.ListPrice, t2.Currency]},
                                    {cols ->
                                        exprs.and(
                                                t2.sku.equal(cols.sku)
                                        )
                                    }).filter{cols ->
                                            exprs.and(
                                                    cols.Currency.equal(currency),
                                                    cols.sku.equal(productSku),
                                                    cols.ValidFrom.lessOrEqual(targetDate)
                                            )
}.sortBy{cols2 -> [order.descNullsLast(cols2.ValidFrom)]}.stream{ it.collect{it}}
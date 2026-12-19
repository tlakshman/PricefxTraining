def targetDate = api.targetDate()
def productSku = api.currentItem("sku")
def qapi = api.queryApi()
def exprs = qapi.exprs()
def orders = qapi.orders()

def t1 = qapi.tables().products()
def t2 = qapi.tables().productExtensionRows("ListPrice")
def t3 = qapi.tables().productExtensionRows("ProductCost")

def results = qapi.source(t1, [t1.sku(), t1.ProductGroup, t1.label()])
        .innerJoin(t2, { cols -> [t2.ValidFrom, t2.ListPrice, t2.Currency] },
                { cols ->
                    exprs.and(
                            t2.sku().equal(cols.sku),
                            t2.ValidFrom.lessOrEqual(targetDate),
                            t2.Currency.equal("EUR")

                    )
                }
        )
        .innerJoin(t3, { cols -> [t3.AvgCost] },
                { cols ->
                    exprs.and(t3.sku().equal(cols.sku)

                    )
                }
        )

        .aggregateBy({ cols -> [cols.sku, cols.ProductGroup, cols.AvgCost] },
                { cols -> [cols.sku, cols.ProductGroup, cols.AvgCost,
                           exprs.max(cols.ListPrice).as("MaxListPrice"),
                           (exprs.max(cols.ListPrice) - cols.AvgCost).as("Margin")] })
        .sortBy{ cols -> [orders.descNullsFirst(cols.sku)] }
        .stream{it.collect{it}}

return results
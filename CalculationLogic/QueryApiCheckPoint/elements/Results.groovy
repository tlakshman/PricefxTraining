def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()
def product = api.product("sku")
def region = api.customer("Region", out.Customer)

def t1 = qapi.tables().products()
def t2 = qapi.tables().productExtensionRows("ProductCost")
def t3 = qapi.tables().companyParameterRows("MarginAdj")
def t4 = qapi.tables().companyParameterRows("AttributeAdj")
def t5 = qapi.tables().companyParameterRows("PackagingAdj")
def t6 = qapi.tables().companyParameterRows("TaxAdj")

return qapi.source(t1, [t1.sku(), t1.ProductGroup, t1.ProductLifeCycle, t1.Size],
        exprs.and(
                t1.sku().equal(product)
        )
)
        .innerJoin(t2, { cols -> [t2.AvgCost]},
                { cols ->
                    exprs.and(
                            t2.sku().equal(cols.sku)
                    )
                }
        )
        .leftOuterJoin(t3, { cols -> [t3.value().as("MarginPct")]},
                { cols ->
                    exprs.and(
                            t3.key1().equal(cols.ProductGroup)
                    )
                }
        )
        .leftOuterJoin(t4, { cols -> [t4.AttributeAdj]},
                { cols ->
                    exprs.and(
                            t4.key1().equal(cols.ProductLifeCycle)
                    )
                }
        )
        .leftOuterJoin(t5, { cols -> [t5.PackagingAdj]},
                { cols ->
                    exprs.and(
                            t5.key1().equal(cols.Size)
                    )
                }
        )
        .leftOuterJoin(t6, { cols -> [t6.value().as("TaxTariffPct")]},
                { cols ->
                    exprs.and(
                            t6.key1().equal(region)
                    )
                }
        )
        .stream { it.collect { it } }
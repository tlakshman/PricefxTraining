def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()
def sku = api.product("sku")

api.trace("Customer", input.CustomerEntry)
api.trace("CustomerOut", out.CustomerEntry)

def region = api.customer("Region", out.CustomerEntry) ?: ""
api.trace("Region", region)

def t1 = qapi.tables().products()
def t2 = qapi.tables().productExtensionRows("ProductCost")
def t3 = qapi.tables().companyParameterRows("PackagingAdj")
def t4 = qapi.tables().companyParameterRows("CompetitionStrategy")
def t5 = qapi.tables().companyParameterRows("TaxAdj")

def results =  qapi.source(t1, [t1.sku(), t1.ProductGroup, t1.BusinessUnit, t1.ProductLifeCycle, t1.Size],
        exprs.and(
                t1.sku().equal(sku)
        )
)
        .innerJoin(t2, { cols -> [t2.AvgCost]},
                { cols ->
                    exprs.and(
                            t2.sku().equal(cols.sku)
                    )
                }
        )
        .leftOuterJoin(t3, { cols -> [t3.PackagingAdj.as("PackagingAdjPct")]},
                { cols ->
                    exprs.and(
                            t3.key1().equal(cols.Size)
                    )
                }
        )
        .leftOuterJoin(t4, { cols -> [t4.CompetitivePositioning]},
                { cols ->
                    exprs.and(
                            t4.key1().equal(cols.BusinessUnit)
                    )
                }
        )
        .leftOuterJoin(t5, { cols -> [t5.value().as("TaxAdjPct")]},
                { cols ->
                    exprs.and(
                            t5.key1().equal(region)
                    )
                }
        )
        .stream { it.collect { it } }

return results.find()
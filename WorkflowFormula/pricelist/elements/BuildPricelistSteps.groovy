def priceListId = pricelist.id

def qapi = api.queryApi()
def exprs = qapi.exprs()
def pli = qapi.tables().priceListLineItems(priceListId)
def t2 = qapi.tables().products()
def t3 = qapi.tables().companyParameterRows("PriceListApprovalLevels")

def queryData = qapi.source(pli, [pli.sku(), pli.MarginAdjPct])
        .innerJoin(t2, { cols -> [t2.BusinessUnit] },
                { cols ->
                    exprs.and(
                            t2.sku().equal(cols.sku)

                    )
                }
        )
        .innerJoin(t3, { cols -> [t3.MarginThreshold] },
                {cols ->
                    exprs.and(
                            t3.key1.equal(cols.BusinessUnit),
                            t3.MarginThreshold.greaterThan(cols.MarginAdjPct)
                    )
                })
        .stream{it.collect{it}}


queryData.each{
    workflow.addApprovalStep("Approval level ${it.MarginThreshold} not met for product ${it.sku}")
            .withUserGroupApprovers("ProductManager")
            .withMinApprovalsNeeded(2)
            .withReasons("Margin for ${it.sku} is only ${it.MarginAdjPct}, should be atleast ${it.MarginThreshold}")

    workflow.addWatcherStep("Approval level ${it.MarginThreshold} not met for product ${it.sku}")
            .withUserGroupWatchers("PriceManager")
            .withReasons("Margin for ${it.sku} is only ${it.MarginAdjPct}, should be atleast ${it.MarginThreshold}")
}
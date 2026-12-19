def lineItemSku = pricegriditem?.sku
def marginPct = pricegriditem?.attribute2
def qapi = api.queryApi()
def exprs = qapi.exprs()

def p = qapi.tables().products()
def a1 = qapi.tables().companyParameterRows("PriceListApprovalLevels")

def queryData = qapi.source(p, [p.sku(), p.BusinessUnit],
        p.sku().equal(lineItemSku))
        .innerJoin(a1, { cols -> [a1.MarginThreshold] },
                { cols ->
                    exprs.and(
                            a1.key1.equal(cols.BusinessUnit),
                            a1.MarginThreshold.greaterThan(marginPct)

                    )
                }
        )
        .stream{it.collect{it}}

queryData.each{
    workflow.addApprovalStep("Approval level ${it.MarginThreshold} not met for product ${it.sku}")
            .withUserGroupApprovers("ProductManager")
            .withMinApprovalsNeeded(2)
            .withReasons("Margin for ${it.sku} is only ${marginPct}, should be atleast ${it.MarginThreshold}")
}
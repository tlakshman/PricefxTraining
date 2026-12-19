def qapi = api.queryApi()
def exprs = qapi.exprs()
def sku = api.product("sku")

def isNewBatch = api.global.currentBatch == null ||
                    !api.global.currentBatch.contains(sku)

if(isNewBatch){
    api.global.currentBatch = api.getBatchInfo()?.collect{it.first()}?.unique() ?: ([sku] as Set)
//    api.trace("currentBatch", api.global.currentBatch)
//    api.trace("APIGlobal", api.global)
}

if(isNewBatch){
    api.logInfo("NewBatchofSKUs", api.jsonEncode(api.global.currentBatch))

    def t1 = qapi.tables().productExtensionRows("ProductCost")

    api.global.productCosts = qapi.source(t1, [t1.sku(), t1.AvgCost],
                                exprs.and(
                                        t1.sku().in(api.global.currentBatch as List)
                                ))
                                .stream{
                                    it.collectEntries{[(it.sku): it.AvgCost as BigDecimal]}
                                }

//    api.trace("APIGlobal2", api.global)
}

return api.global.productCosts[sku]
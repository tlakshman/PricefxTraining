def table = api.findLookupTable("SeasonalRate")
def filters = [
        Filter.equal("lookupTable.id", table.id),
        Filter.equal("key1", api.customer("attribute5", out.Customer)),
        Filter.equal("key2", api.product("attribute1")),
        Filter.greaterOrEqual("key3", api.targetDate().format('dd/MM/yyyy'))

]

//api.trace("Region", api.customer("attribute5", out.Customer))
//api.trace("ProdGroup", api.product("attribute1"))

def seasonalRates = api.find("MLTV3", 0, api.getMaxFindResultsLimit(),"key1", *filters)
//def seasonalRates = api.findLookupTableValues("SeasonalRate", *filters)
def seasonalRate = 0.0

def sorted = seasonalRates.sort(false)  { it.key3 }.reverse()
seasonalRate = sorted.getAt(0)?.attribute1

return seasonalRate? seasonalRate: 0.0
def filters = [
        Filter.equal("key1", out.CustomerRegion.getAt(0)['attribute5']),
        Filter.equal("key2", out.ProductGroup.getAt(0)['attribute1']),
        Filter.greaterOrEqual("key3", api.targetDate().format('dd/MM/yyyy'))

]

def seasonalRates = api.findLookupTableValues("SeasonalRate", *filters)
def seasonalRate = 0.0

def sorted = seasonalRates.sort(false)  { it.key3 }.reverse()
seasonalRate = sorted.getAt(0).attribute1

return seasonalRate

//api.trace("key1", out.CustomerRegion.getAt(0)['attribute5'])
//api.trace("key2", out.ProductGroup.getAt(0)['attribute1'])
//api.trace("key3", api.targetDate().format('dd/MM/yyyy'))
//api.trace("seasonalRate", seasonalRate)
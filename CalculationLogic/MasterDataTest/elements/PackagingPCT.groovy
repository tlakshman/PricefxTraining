def table = api.findLookupTable("PackagingAdj")
def filters = [
        Filter.equal("lookupTable.id", table.id),
        Filter.equal("name", api.product("attribute5"))
]

def packagingPct = api.find("MLTV", 0, "name", *filters).getAt("attribute1")

return packagingPct.getAt(0).toString().toBigDecimal()
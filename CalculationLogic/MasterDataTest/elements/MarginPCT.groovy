def table = api.findLookupTable("MarginAdj")
def filters = [
        Filter.equal("lookupTable.id", table.id),
        Filter.equal("name", api.product("attribute1"))
]

def marginPct = api.find("LTV", 0, "name", *filters).getAt("value")


return marginPct
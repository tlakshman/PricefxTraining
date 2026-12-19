def table = api.findLookupTable("AttributeAdj")
def filters = [
        Filter.equal("lookupTable.id", table.id),
        Filter.equal("name", api.product("attribute6"))
]

def attributePct = api.find("MLTV", 0, "name", *filters).getAt("attribute1")

return attributePct.getAt(0).toString().toBigDecimal()
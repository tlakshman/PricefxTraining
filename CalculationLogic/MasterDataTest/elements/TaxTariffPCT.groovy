def table = api.findLookupTable("TaxAdj")
def filters = [
        Filter.equal("lookupTable.id", table.id),
        Filter.equal("name", api.customer("attribute5", out.Customer))
]

def taxTariffPct = api.find("LTV", 0, "name", *filters).getAt("value")


return taxTariffPct
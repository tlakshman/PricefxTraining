def filters = [
        Filter.equal("name", "ProductCost"),
        Filter.equal("sku", api.product("sku"))
]

List<String> fields = ["attribute1"]

def avgCost = 0.0
avgCost = api.find('PX', 0, 1, null, fields, *filters).getAt(0).attribute1


return avgCost.toBigDecimal()
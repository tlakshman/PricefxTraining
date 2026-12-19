def row = [:]
def filters = [
        Filter.equal("name", "ProductCost"),
        Filter.equal("sku", api.product("sku"))
]

List<String> fields = ["sku", "attribute2", "attribute3"]

api.stream("PX", null, fields, *filters)?.withCloseable {iterator ->
    iterator.each{comp ->
        if(comp.sku == api.product("sku")){
            row = [
                    "List Price" : comp.attribute2,
                    "Currency" : comp.attribute3
            ]
        }
        api.trace("row", row)
    }
}

return row
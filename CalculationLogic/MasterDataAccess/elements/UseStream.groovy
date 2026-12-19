def row = [:]
List<String> fields = ["sku", "attribute1", "attribute2"]
//def iterator = api.stream("P", "sku", fields)

api.stream("P", "sku", fields)?.withCloseable { iterator ->
    iterator.each {comp->
        if(comp.sku != null && comp.attribute1 != null){
            row = [
                    "sku" : comp.sku,
                    "ProductGroup" : comp.attribute1,
                    "BusinessUnit" : comp.attribute2
            ]
        }

//        api.trace("Row: ", row)
    }
}

return row
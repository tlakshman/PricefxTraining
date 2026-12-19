def row = [:]

List<String> fields = ["value"]

def filters = [
        Filter.equal("name", "MarginAdj")
]

api.stream("LTV", "value", *filters)?.withCloseable {iterator->
    iterator.each{comp ->
        if(comp.value > '12'){
            row = [
                    "Value" : comp.value
            ]
        }
        api.trace("value", comp.value)
        api.trace("row", row)

    }
}

return row
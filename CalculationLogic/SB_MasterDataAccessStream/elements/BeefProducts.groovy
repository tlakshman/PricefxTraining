def row = [:]

List<String> fields = ["attribute1", "attribute3", "attribute4", "attribute5"]

api.stream("P", "attribute3", fields)?.withCloseable { iterator ->
    iterator.each{comp->
        if(comp.attribute1 == "Beef"){
            row = [
                    "Product Class" : comp.attribute3,
                    "Competition" : comp.attribute4,
                    "Size" : comp.attribute5,

            ]
//            api.trace("row", row)
        }
    }
}


return row
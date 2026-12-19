def filter = Filter.equal("name", "Spagetti M")

List<String> fields = ["name", "attribute5"]

def ret = api.find('C', 0, 1, null, fields, filter)
return ret
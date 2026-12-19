def filter = Filter.equal('sku', api.product("sku"))

List<String> fields = ["attribute1"]
return api.find('P', 0, 1, null, fields, filter)
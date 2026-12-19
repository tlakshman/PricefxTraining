def lowProdCost = api.find('PX', 0, api.getMaxFindResultsLimit(), "attribute1", Filter.equal("name", "ProductCost")).getAt(0).attribute1
return lowProdCost
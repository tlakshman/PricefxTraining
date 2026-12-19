BigDecimal lowListPrice = api.find('PX', 0, api.getMaxFindResultsLimit(), "attribute2", Filter.equal("name", "ListPrice")).getAt(0).attribute2
return lowListPrice
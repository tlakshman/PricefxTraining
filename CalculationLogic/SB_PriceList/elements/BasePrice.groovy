def basePrice = out.ProductCost?.AvgCost

if(basePrice == null){
    api.criticalAlert("Base price could not be derived")
    return 0.0
}

return basePrice
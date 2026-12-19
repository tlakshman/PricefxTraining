def compPositioning = out.ProductCost?.CompetitivePositioning

if (compPositioning == null){
    api.addWarning("Unable to determine Competitive Positioning for Business Unit ${out.ProductCost?.BusinessUnit}")
    return 0.0
}
else{
    compPositioning = compPositioning * out.BasePrice
}

return compPositioning
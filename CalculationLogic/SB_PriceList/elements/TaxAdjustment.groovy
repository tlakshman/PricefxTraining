def taxAdjPct = out.ProductCost?.TaxAdjPct

if (taxAdjPct == null){
    api.addWarning("Unable to determine TaxAdjPct for Region")
    return 0.0
}

return taxAdjPct * out.BasePrice

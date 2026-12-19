def packagingAdjPct = out.ProductCost?.PackagingAdjPct

if (packagingAdjPct == null){
    api.addWarning("Unable to determine PackagingAdjPct for Product size ${out.ProductCost?.Size}")
    return 0.0
}

return packagingAdjPct
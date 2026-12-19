def PackagingPct = out.Results.find()?.PackagingAdj
return out.Results.find()?.AvgCost * (PackagingPct ? PackagingPct : 0.0)
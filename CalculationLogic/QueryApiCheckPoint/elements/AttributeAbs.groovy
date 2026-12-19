def attributePct = out.AttributeAdjPct
return out.Results.find()?.AvgCost * (attributePct? attributePct : 0.0)
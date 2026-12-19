def marginPct = out.MarginAdjPct ?: 0.0

return out.Results.find()?.AvgCost * (marginPct ? marginPct : 0.0)
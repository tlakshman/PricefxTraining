def taxTariff = out.Results.find()?.TaxTariffPct
return out.Results.find()?.AvgCost * (taxTariff? taxTariff : 0.0)
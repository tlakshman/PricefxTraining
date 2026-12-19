
//rounding large decimal values
PocketMargin=out.PocketMarginAlertThreshold.setScale(2, RoundingMode.HALF_UP)
ListPrice=out.ListPrice.setScale(2, RoundingMode.HALF_UP)
ExchangeRate=out.ExchangeRate.setScale(2, RoundingMode.HALF_UP)


assert PocketMargin == 0.15
assert out.PriceStrategy == ["CriticalAlert": 0.0, "RedAlert": 0.35]
//assert ListPrice == 5.80
assert ExchangeRate== 0.91
assert out.BusinessUnitCritical == "Alcoholic"
assert out.PriceStrategyLowestRed == [["BusinessUnit":"Sausage"],["BusinessUnit":"Toppings"]]
assert out.ProductLifeCycles == [["ProductLifeCycle": "Decline"],
                                 ["ProductLifeCycle": "Growth"],
                                 ["ProductLifeCycle": "Introduction"],
                                 ["ProductLifeCycle": "Maturity"]]

return "Passed!"
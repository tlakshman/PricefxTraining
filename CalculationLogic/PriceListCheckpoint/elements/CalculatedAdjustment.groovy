if( input.Adjustment == null){
    return 0.0
}
BigDecimal AdjPct = input.Adjustment ?: 0.0

api.trace("AdjPct", AdjPct)
return AdjPct * out.ListPrice
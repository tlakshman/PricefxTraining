if(out.Calculations?.ListPrice == 0.0){
    api.criticalAlert("List price not found for Product")
}

return out.Calculations?.ListPrice ?: 0.0 as BigDecimal
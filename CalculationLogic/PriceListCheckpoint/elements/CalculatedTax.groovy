if (out.TaxPCT == 0.0){
    return 0.0
}

BigDecimal tax = out.TaxPCT * out.ListPrice

return tax
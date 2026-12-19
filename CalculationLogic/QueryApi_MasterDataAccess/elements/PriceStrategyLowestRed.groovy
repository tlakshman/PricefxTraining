def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()

def t1 = qapi.tables().companyParameterRows("PriceStrategy")
def results = []
def map = [:]
def prevAlert = 0.0
def lowAlert = 0.0

qapi.source(t1, [t1.key1(), t1.RedAlert])
        .sortBy { cols -> [
                order.ascNullsFirst(cols.RedAlert)
        ] }
        .stream { it.each{ row  ->
            if (prevAlert == 0.0)
                lowAlert = row.RedAlert
            if (prevAlert == 0.0 || (prevAlert == row.RedAlert && row.RedAlert == lowAlert)) {
                map = ["BusinessUnit": row.key1]
                results << map
                prevAlert = row.RedAlert
            }
        } }

return results
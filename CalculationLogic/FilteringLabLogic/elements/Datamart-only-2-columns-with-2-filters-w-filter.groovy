def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()

def t1 = qapi.tables().datamart("Transaction")

return qapi.source(t1, [t1.TransactionId, t1.CustomerId, t1.ProductId])
        .filter { cols ->
            exprs.and(
                    cols.CustomerId.equal("CD-00001"),
                    cols.ProductId.equal("MB-0002")
            )
        }
        .stream { it.collect { it } }
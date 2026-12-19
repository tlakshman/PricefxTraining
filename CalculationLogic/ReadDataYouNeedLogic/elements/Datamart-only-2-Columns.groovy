def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()

def t1 = qapi.tables().datamart("Transaction")

return qapi.source(t1, [t1.TransactionId, t1.Label, t1.ProductId])
        .stream { it.collect { it } }
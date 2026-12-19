def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()

def t1 = qapi.tables().datamart("Transaction")

def results =  qapi.source(t1, [t1.TransactionId, t1.CustomerId, t1.ProductId])
        .stream { it.collect { it } }

return results.findAll{
    it.ProductId == 'MB-0002' && it.CustomerId == 'CD-00001'
}
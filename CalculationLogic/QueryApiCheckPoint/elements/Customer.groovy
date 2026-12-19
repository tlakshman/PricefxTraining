def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()

def t1 = qapi.tables().customers()

def results = qapi.source(t1, [t1.customerId()],
        exprs.and(
                t1.customerId().equal("CD-00015")
        )
)
        .stream { it.collect { it } }

return results.find()?.customerId
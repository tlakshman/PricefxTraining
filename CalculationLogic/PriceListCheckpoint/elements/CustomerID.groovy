def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()


def t1 = qapi.tables().customers()

api.trace("input", input)
api.global.variable1 = "VAR"
api.trace("global", api.global)
def customer =  qapi.source(t1, [t1.customerId(), t1.Region, t1.CustomerCurrency],
        exprs.and(
                t1.customerId().equal(input.CustomerEntry)
        )
)
        .stream { it.collect { it } }

return customer.find()
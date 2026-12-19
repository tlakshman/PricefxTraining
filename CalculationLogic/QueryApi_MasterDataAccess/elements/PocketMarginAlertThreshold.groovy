def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()

def t1 = qapi.tables().companyParameterRows("PocketMarginAlertThreshold")

def filters = []
filters = [
        t1.ProductGroup.equal("Beef"),
        t1.AlertSeverity.equal("Red")
]
def expr = filters ? exprs.and(*filters) : exprs.bool(true).equal(true)
def results = qapi.source(t1, [t1.ProductGroup, t1.AlertSeverity, t1.Threshold], expr)
        .stream { it.collect { it } }

return results.find()?.Threshold
def qapi = api.queryApi()
def exprs = qapi.exprs()
def order = qapi.orders()

def t1 = qapi.tables().companyParameterRows("AttributeAdj")
def results = []
def map = [:]

qapi.source(t1, [t1.key1()])
        .stream {it.each{ row  ->
                map = ["ProductLifeCycle": row.key1]
                results << map

        } }

return results
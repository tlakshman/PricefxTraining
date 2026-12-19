import net.pricefx.formulaengine.scripting.queryapi.tables.QapiDatamart

def qapi = api.queryApi()
def exprs = qapi.exprs()
def orders = qapi.orders()

def resultMatrix = api.newMatrix('Customer', 'Year', 'Average Price')

def Product = api.product("sku")
def Region = api.customer("Region", "CD-00004")

def t1 = qapi.tables().datamart("Transaction", [(QapiDatamart.Options.CURRENCY): "USD"])

return qapi.source(t1, [t1.TransactionId, t1.CustomerId, t1.InvoiceDate, t1.ListPrice, t1.Quantity],
        exprs.and(
                t1.Region.equal(Region),
                t1.ListPrice.greaterThan(0),
                t1.InvoiceDate.isNotNull(),
                t1.ProductId.equal(Product)
        )
)
        .aggregateBy({ cols -> [cols.CustomerId,cols.InvoiceDate] },
                { cols -> [(cols.CustomerId),cols.InvoiceDate,exprs.avg(cols.ListPrice/cols.Quantity).as("ListPrice")] })
        .sortBy { cols -> [orders.ascNullsFirst(cols.CustomerId), orders.ascNullsFirst(cols.InvoiceDate)] }
        .stream { it.collect { it } }
//        .stream{ it.each{row ->
//            resultMatrix.addRow([
//                    "Customer" : row.CustomerId,
//                    "Year" : row.InvoiceDate,
//                    "Average Price" : row.ListPrice
//            ])
//        }}

//return resultMatrix
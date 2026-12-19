def compData = []
def data = null
def start = 0

while( data = api.find('PCOMP', start, api.getMaxFindResultsLimit(), null, null, null))
{
    start += data.size()
    for(row in data){
        compData << row
    }

}

return compData
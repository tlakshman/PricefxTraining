
// return api.findLookupTableValues("ApprovalLevelsRevenue", null).getAt("attribute1")

//def revenueThresholds = api.find('LT', 0, api.getMaxFindResultsLimit(), null, null, Filter.equal("uniqueName", "ApprovalLevelsRevenue"))

def rt = api.find("MLTV", 0, "name", Filter.equal("lookupTable.id", out.ApprovalLevelsRevenueId)).getAt("attribute1")
//def rt = api.findLookupTableValues("ApprovalLevelsRevenue", ["attribute1"], null)
def revenueThreshold = []
def key = 'attribute1'

//api.trace("rt", rt)
rt.collect{
    revenueThreshold << [(key): it]
}

//api.trace("revenueThreshold", revenueThreshold)
return revenueThreshold
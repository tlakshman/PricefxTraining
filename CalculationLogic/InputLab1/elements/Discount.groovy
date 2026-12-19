def discount = out.DiscountPct == null? 0.0 : out.DiscountPct

return discount * out.Price
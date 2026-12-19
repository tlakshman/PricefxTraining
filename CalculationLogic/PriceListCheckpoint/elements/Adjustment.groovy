if (api.isInputGenerationExecution()) {
    return api.inputBuilderFactory()
            .createUserEntry("Adjustment")
            .setLabel("Adjustment")
            .setFormatType("PERCENT")
            .getInput()
}

return input.Adjustment ?: 0.0 as BigDecimal

if (api.isInputGenerationExecution()) {
    return api.inputBuilderFactory()
            .createCustomerEntry("CustomerEntry")
            .setLabel("Customer")
            .setRequired(true)
            .getInput()
}

return input.CustomerEntry ?: ""

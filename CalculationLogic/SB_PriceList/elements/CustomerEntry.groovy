if (api.isInputGenerationExecution()) {
    return api.inputBuilderFactory()
            .createCustomerEntry("CustomerEntry")
            .setLabel("CustomerEntry")
            .getInput()
}

if (input.CustomerEntry == null){
    api.criticalAlert("Customer input missing")

}

return input.CustomerEntry ?: ""

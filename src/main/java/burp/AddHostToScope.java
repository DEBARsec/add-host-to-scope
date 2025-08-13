package burp;

import burp.api.montoya.BurpExtension;
import burp.api.montoya.MontoyaApi;

public class AddHostToScope implements BurpExtension
{
    private static final String NAME = "Add Host to Scope";
    private static final String VERSION = "1.0.0";
    private static final String AUTHOR = "DEBARsec";

    @Override
    public void initialize(MontoyaApi api)
    {
        api.extension().setName(NAME);

        api.logging().logToOutput("Loading %s version %s".formatted(NAME, VERSION));
        api.logging().logToOutput("Created by %s".formatted(AUTHOR));

        api.userInterface().registerContextMenuItemsProvider(new AddHostToScopeContextMenuItemsProvider(api));
    }
}

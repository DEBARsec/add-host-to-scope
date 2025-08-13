package example.contextmenu;

import burp.api.montoya.BurpExtension;
import burp.api.montoya.MontoyaApi;

public class AddHostToScope implements BurpExtension
{
    private static final String name = "Add Host to Scope";
    private static final String version = "1.0.0";
    private static final String author = "DEBARsec";

    @Override
    public void initialize(MontoyaApi api)
    {
        api.extension().setName(name);

        api.logging().logToOutput("Loading %s version %s".formatted(name, version));
        api.logging().logToOutput("Created by %s".formatted(author));

        api.userInterface().registerContextMenuItemsProvider(new AddHostToScopeContextMenuItemsProvider(api));
    }
}

package example.contextmenu;

import java.awt.Component;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JMenuItem;

import burp.api.montoya.MontoyaApi;
import burp.api.montoya.http.message.HttpRequestResponse;
import burp.api.montoya.scope.Scope;
import burp.api.montoya.ui.contextmenu.ContextMenuEvent;
import burp.api.montoya.ui.contextmenu.ContextMenuItemsProvider;

public class AddHostToScopeContextMenuItemsProvider implements ContextMenuItemsProvider
{

    private final MontoyaApi api;

    public AddHostToScopeContextMenuItemsProvider(MontoyaApi api)
    {
        this.api = api;
    }

    @Override
    public List<Component> provideMenuItems(ContextMenuEvent event)
    {
        List<Component> menuItemList = new ArrayList<>();

        JMenuItem addHostToScopeItem = new JMenuItem("Add Host to Scope");

        HttpRequestResponse requestResponse = event.messageEditorRequestResponse().isPresent() ? event.messageEditorRequestResponse().get().requestResponse() : event.selectedRequestResponses().get(0);

        if (requestResponse != null && requestResponse.httpService() != null)
        {
            addHostToScopeItem.addActionListener(l -> {
                String host = requestResponse.httpService().toString();
                Scope scope = api.scope();

                if (! scope.isInScope(host)) {
                    api.logging().logToOutput("Adding host to scope: %s".formatted(host));
                    scope.includeInScope(host);
                }  else {
                    api.logging().logToOutput("Host is already in scope.");
                }
            });

            menuItemList.add(addHostToScopeItem);
        }
        
        return menuItemList;
    }
}

package com.selammdm.mdm_back_end.guice.module;

import com.google.inject.servlet.ServletModule;
import com.selammdm.mdm_back_end.plugin.rest.PluginAccessFilter;
import com.selammdm.mdm_back_end.rest.filter.ApiOriginFilter;
import com.selammdm.mdm_back_end.rest.filter.PublicIPFilter;

/**
 * <p>A main module for REST API. Configures the common behavior for all resources.</p>
 *
 * @author isv
 */
public class MainRestModule extends ServletModule {

    /**
     * <p>Constructs new <code>MainRestModule</code> instance. This implementation does nothing.</p>
     */
    public MainRestModule() {
    }

    protected void configureServlets() {
        this.filter("/rest/*").through(ApiOriginFilter.class);
        // Deprecated and shouldn't be used
        this.filter("/api/*").through(ApiOriginFilter.class);
    }

}

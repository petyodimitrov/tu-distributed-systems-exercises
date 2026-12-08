package bg.tusofia.cst.ds.rest;

import com.sun.jersey.api.container.httpserver.HttpServerFactory;
import com.sun.jersey.api.core.ClasspathResourceConfig;
import com.sun.jersey.api.core.ResourceConfig;
import com.sun.net.httpserver.HttpServer;

public class Main {

    public static void main(String[] args) throws Exception {
        System.out.println("Running REST web service...");
        ResourceConfig config = new ClasspathResourceConfig();
        // WADL generation relies on an old JAXB version, which fails on JDK 11+
        config.getFeatures().put(ResourceConfig.FEATURE_DISABLE_WADL, true);
        HttpServer server = HttpServerFactory.create("http://localhost:9998/", config);
        server.start();
    }

}

package bg.tusofia.cst.ds.xml.validators;

import org.w3c.dom.bootstrap.DOMImplementationRegistry;
import org.w3c.dom.ls.DOMImplementationLS;
import org.w3c.dom.ls.LSInput;
import org.w3c.dom.ls.LSResourceResolver;

import java.io.InputStream;
import java.util.Objects;

/**
 * Internal class to allow loading the reference to the XSD.
 */
public class ResourceResolver implements LSResourceResolver {

    private final String basePath;

    public ResourceResolver() {
        this.basePath = null;
    }

    @Override
    public LSInput resolveResource(String type, String namespaceURI, String publicId, String systemId, String baseURI) {
        // note: in this sample, the XSD's are expected to be in the root of the classpath
        InputStream resourceAsStream = this.getClass().getClassLoader().getResourceAsStream(buildPath(systemId));
        Objects.requireNonNull(resourceAsStream, String.format("Could not find the specified xsd file: %s", systemId));
        LSInput input = createInput();
        input.setPublicId(publicId);
        input.setSystemId(systemId);
        input.setBaseURI(baseURI);
        input.setByteStream(resourceAsStream);
        input.setEncoding("UTF-8");
        return input;
    }

    private static LSInput createInput() {
        try {
            DOMImplementationLS domImplementation =
                    (DOMImplementationLS) DOMImplementationRegistry.newInstance().getDOMImplementation("LS");
            return domImplementation.createLSInput();
        } catch (Exception ex) {
            throw new IllegalStateException("Could not create LSInput", ex);
        }
    }

    private String buildPath(String systemId) {
        return basePath == null ? systemId : String.format("%s/%s", basePath, systemId);
    }
}
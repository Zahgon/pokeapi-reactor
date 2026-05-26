package skaro.pokeapi;

import java.net.URI;
import javax.validation.constraints.NotNull;

public class PokeApiConfigurationProperties {

    @NotNull
    private URI baseUri;

    private int maxBytesToBuffer = 565_000;

    public URI getBaseUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseUri(URI baseUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxBytesToBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxBytesToBuffer(int maxBytesToBuffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

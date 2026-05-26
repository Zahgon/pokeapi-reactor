package skaro.pokeapi.resource.item;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ItemSprites {

    private String imageUrl;

    @JsonProperty("default")
    public String getImageUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("default")
    public void setImageUrl(String imageUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

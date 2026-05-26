package skaro.pokeapi.resource;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class NamedApiResourceList<T extends PokeApiResource> implements PokeApiResource {

    private Integer count;

    private String next;

    private String previous;

    private List<NamedApiResource<T>> results;

    public Integer getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCount(Integer count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNext(String next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPrevious() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrevious(String previous) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<T>> getResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResults(List<NamedApiResource<T>> results) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @JsonIgnore
    public Integer getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @JsonIgnore
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

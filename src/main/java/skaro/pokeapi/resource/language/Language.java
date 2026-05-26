package skaro.pokeapi.resource.language;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.utils.locale.Localizable;

public class Language implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private Boolean official;

    private String iso639;

    private String iso3166;

    private List<Name> names;

    public Integer getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(Integer id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getOfficial() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOfficial(Boolean official) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getIso639() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIso639(String iso639) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getIso3166() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIso3166(String iso3166) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

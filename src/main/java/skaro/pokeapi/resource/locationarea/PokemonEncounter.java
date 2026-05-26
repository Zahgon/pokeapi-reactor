package skaro.pokeapi.resource.locationarea;

import java.util.List;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.VersionEncounterDetail;
import skaro.pokeapi.resource.pokemon.Pokemon;

public class PokemonEncounter {

    private NamedApiResource<Pokemon> pokemon;

    private List<VersionEncounterDetail> versionDetails;

    public NamedApiResource<Pokemon> getPokemon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokemon(NamedApiResource<Pokemon> pokemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VersionEncounterDetail> getVersionDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionDetails(List<VersionEncounterDetail> versionDetails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

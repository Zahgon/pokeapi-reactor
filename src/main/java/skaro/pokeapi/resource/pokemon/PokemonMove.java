package skaro.pokeapi.resource.pokemon;

import java.util.List;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.move.Move;

public class PokemonMove {

    private NamedApiResource<Move> move;

    private List<PokemonMoveVersion> versionGroupDetails;

    public NamedApiResource<Move> getMove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMove(NamedApiResource<Move> move) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonMoveVersion> getVersionGroupDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionGroupDetails(List<PokemonMoveVersion> versionGroupDetails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

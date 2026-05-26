package skaro.pokeapi.query;

public class PageQuery {

    private Integer limit;

    private Integer offset;

    public PageQuery(int limit, int offset) {
        this.limit = limit;
        this.offset = offset;
    }

    public Integer getLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLimit(Integer limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOffset(Integer offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

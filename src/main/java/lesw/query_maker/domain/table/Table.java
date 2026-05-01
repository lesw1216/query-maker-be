package lesw.query_maker.domain.table;

import lesw.query_maker.domain.table.dto.TableDTO;

public interface Table {

    String writeTableCreateQuery(TableDTO tableDTO);
}
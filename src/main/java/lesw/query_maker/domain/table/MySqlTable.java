package lesw.query_maker.domain.table;

import lesw.query_maker.domain.table.dto.TableDTO;

public class MySqlTable implements Table {

    @Override
    public String writeTableCreateQuery(TableDTO tableDTO) {
        return "CREATE " + tableDTO.getTableName() ;
    }
}

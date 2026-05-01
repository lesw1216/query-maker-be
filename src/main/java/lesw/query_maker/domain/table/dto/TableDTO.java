package lesw.query_maker.domain.table.dto;

import lesw.query_maker.domain.DbType;
import lombok.*;

@Setter
@Getter
@ToString
@NoArgsConstructor
public class TableDTO {

    private DbType dbType;
    private String tableName;
}

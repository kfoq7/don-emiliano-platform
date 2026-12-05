package pe.donemiliano.system.shared.domain;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public class BaseScopedEntity extends BaseEntity {

    @Column
    private UUID branchId;
}

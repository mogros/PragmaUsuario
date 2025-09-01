
package co.com.autenticacion.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table("usuarios")
public class Usuario {

    @Id
    private Long id;

    @NotBlank(message = "nombres es obligatorio")
    @Column("nombres")
    private String nombres;

    @NotBlank(message = "apellidos es obligatorio")
    @Column("apellidos")
    private String apellidos;

    @Past(message = "fechaNacimiento debe ser en el pasado")
    @Column("fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @Column("direccion")
    private String direccion;

    @Column("telefono")
    private String telefono;

    @NotBlank(message = "correoElectronico es obligatorio")
    @Email(message = "correoElectronico debe ser un email válido")
    @Column("correo_electronico")
    private String correoElectronico;

    @NotNull(message = "salarioBase es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "salarioBase debe ser >= 0")
    @DecimalMax(value = "15000000.0", inclusive = true, message = "salarioBase debe ser <= 15000000")
    @Column("salario_base")
    private BigDecimal salarioBase;
}

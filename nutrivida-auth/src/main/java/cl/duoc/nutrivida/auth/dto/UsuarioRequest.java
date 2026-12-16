
package cl.duoc.nutrivida.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Cuerpo de datos para crear y editar usuarios desde el panel de administración.
public record UsuarioRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        String nombre,

        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "El correo no tiene un formato válido")
        @Size(max = 150, message = "El correo no puede superar los 150 caracteres")
        String correo,

        // En edición puede venir vacía para conservar la contraseña anterior.
        // Por eso aquí solo limito el largo máximo: el mínimo de 8 lo exijo en el
        // servicio, que es el único que sabe si estoy creando o editando.
        @Size(max = 72, message = "La contraseña no puede superar los 72 caracteres")
        String password,

        @NotBlank(message = "El rol es obligatorio")
        String rol,

        // Permite activar o desactivar una cuenta.
        boolean activo
) {
}

package pl.mp.barbershopbookingapi.rest.internal.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class CreateBookingRequest {
    @Future(message = "startTime must be in future")
    @NotNull(message = "startTime is required")
    private LocalDateTime startTime;
    @NotNull(message = "clientId is required")
    private Integer clientId;   //TODO: retrieve clientId from the authenticated user context
    @NotNull(message = "employeeId is required")
    private Integer employeeId;
    @NotNull(message = "serviceId is required")
    private Integer serviceId;
}

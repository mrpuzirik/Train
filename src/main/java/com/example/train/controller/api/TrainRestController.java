package com.example.train.controller.api;

import com.example.train.model.*;
import com.example.train.service.TrainService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trains")
public class TrainRestController {

    private final TrainService service;

    public TrainRestController(TrainService service) {
        this.service = service;
    }

    @Operation(
            summary = "Create train",
            description = "Creates a new train without route"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Train created"),
            @ApiResponse(responseCode = "400", description = "Invalid request"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    @PostMapping
    public ResponseEntity<Long> create(@RequestBody @Valid TrainSchedule train) {
        Long id = service.createTrain(train);
        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }

    @Operation(
            summary = "Create train with route",
            description = "Creates a new train together with its route stops in a single transaction"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Train with route successfully created"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request body or route data"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    @PostMapping("/with-route")
    public ResponseEntity<Long> createWithRoute(
            @Parameter(
                    description = "Train data with route stops",
                    required = true
            )
            @RequestBody @Valid TrainWithRouteRequest request
    ) {
        Long id = service.createTrainWithRoute(
                request.getTrain(),
                request.getStops()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(id);
    }


    @Operation(
            summary = "Get trains",
            description = "Returns trains with optional filtering by status and pagination"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "400", description = "Invalid parameters")
    })
    @GetMapping
    public ResponseEntity<List<TrainSchedule>> getAll(
            @Parameter(description = "Train status for filtering")
            @RequestParam(required = false) TrainStatus status,

            @Parameter(description = "Page number", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") int size
    ) {
        if (page < 0 || size <= 0) {
            return ResponseEntity.badRequest().build();
        }

        if (status != null) {
            return ResponseEntity.ok(
                    service.getTrainsByStatusPaged(status, page, size)
            );
        }

        return ResponseEntity.ok(
                service.getTrainsPage(page, size)
        );
    }


    @Operation(
            summary = "Get train by id",
            description = "Returns train by its identifier"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Train found"),
            @ApiResponse(responseCode = "404", description = "Train not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TrainSchedule> getById(@PathVariable Long id) {
        return service.getTrain(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @Operation(
            summary = "Update train",
            description = "Updates train completely"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Updated"),
            @ApiResponse(responseCode = "404", description = "Not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Long id,
            @RequestBody TrainSchedule train
    ) {
        if (service.getTrain(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        train.setId(id);
        service.updateTrain(train);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Patch train",
            description = "Partially updates train status (RFC 7386)"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Updated"),
            @ApiResponse(responseCode = "400", description = "Invalid patch"),
            @ApiResponse(responseCode = "404", description = "Not found"),
            @ApiResponse(responseCode = "415", description = "Unsupported Media Type")
    })
    @PatchMapping(
            value = "/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Void> patch(
            @PathVariable Long id,
            @RequestBody TrainSchedule patch
    ) {
        var existingOpt = service.getTrain(id);

        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        TrainSchedule existing = existingOpt.get();

        if (patch.getStatus() != null) {
            existing.setStatus(patch.getStatus());
        }

        service.updateTrain(existing);
        return ResponseEntity.ok().build();
    }


    @Operation(
            summary = "Delete train",
            description = "Deletes train and its route"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Deleted"),
            @ApiResponse(responseCode = "404", description = "Not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.getTrain(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        service.deleteTrain(id);
        return ResponseEntity.noContent().build();
    }


    @Operation(
            summary = "Get train route",
            description = "Returns all route stops for a specific train by its identifier"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Route successfully returned"),
            @ApiResponse(responseCode = "404", description = "Train not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{id}/route")
    public ResponseEntity<List<RouteStop>> route(
            @Parameter(description = "Train identifier", example = "1")
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(service.getRoute(id));
    }

    @Operation(
            summary = "Station schedule",
            description = "Returns schedule of all trains for the given station"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Station schedule returned"),
            @ApiResponse(responseCode = "400", description = "Missing or invalid station name"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/station")
    public ResponseEntity<List<StationScheduleItem>> station(
            @Parameter(
                    description = "Station name",
                    example = "Kyiv",
                    required = true
            )
            @RequestParam String name
    ) {
        return ResponseEntity.ok(service.getStationSchedule(name));
    }

}

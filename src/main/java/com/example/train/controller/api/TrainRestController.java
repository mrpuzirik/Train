package com.example.train.controller.api;

import com.example.train.model.TrainSchedule;
import com.example.train.service.TrainScheduleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/trains")
public class TrainRestController {

    private final TrainScheduleService service;

    public TrainRestController(TrainScheduleService service) {
        this.service = service;
    }


    @Operation(
            summary = "Get all trains",
            description = "Returns list of all trains. Supports optional pagination."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of trains returned")
    })
    @GetMapping
    public ResponseEntity<List<TrainSchedule>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }


    @Operation(
            summary = "Get train by ID",
            description = "Returns a single train by its ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Train found"),
            @ApiResponse(responseCode = "404", description = "Train not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TrainSchedule> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getById(id));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


    @Operation(
            summary = "Create train",
            description = "Creates a new train"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Train created"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<TrainSchedule> create(
            @Valid @RequestBody TrainSchedule train
    ) {
        service.save(train);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(train);
    }


    @Operation(
            summary = "Update train",
            description = "Fully updates an existing train"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Train updated"),
            @ApiResponse(responseCode = "400", description = "Invalid request body"),
            @ApiResponse(responseCode = "404", description = "Train not found")
    })
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<TrainSchedule> update(
            @PathVariable Long id,
            @Valid @RequestBody TrainSchedule train
    ) {
        try {
            service.update(id, train);
            return ResponseEntity.ok(service.getById(id));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


    @Operation(
            summary = "Partially update train",
            description = "Partially updates train using JSON Merge Patch (RFC 7386)"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Train updated"),
            @ApiResponse(responseCode = "400", description = "Invalid patch document"),
            @ApiResponse(responseCode = "404", description = "Train not found"),
            @ApiResponse(responseCode = "415", description = "Unsupported Media Type")
    })
    @PatchMapping(
            value = "/{id}",
            consumes = "application/merge-patch+json"
    )
    public ResponseEntity<TrainSchedule> patch(
            @PathVariable Long id,
            @RequestBody Map<String, Object> patch
    ) {
        try {
            TrainSchedule train = service.getById(id);

            if (patch.containsKey("trainNumber")) {
                train.setTrainNumber((String) patch.get("trainNumber"));
            }
            if (patch.containsKey("status")) {
                train.setStatus(
                        Enum.valueOf(
                                train.getStatus().getDeclaringClass(),
                                patch.get("status").toString()
                        )
                );
            }

            service.save(train);
            return ResponseEntity.ok(train);

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception ex) {
            return ResponseEntity.badRequest().build();
        }
    }


    @Operation(
            summary = "Delete train",
            description = "Deletes train by ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Train deleted"),
            @ApiResponse(responseCode = "404", description = "Train not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}


package hr.java.spring.boot.Example.controller;

import hr.java.spring.boot.Example.domain.Hardware;
import hr.java.spring.boot.Example.dto.HardwareDTO;
import hr.java.spring.boot.Example.service.HardwareService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HardwareControllerTest {

    @Mock
    private HardwareService hardwareService;

    @InjectMocks
    private HardwareController hardwareController;

    @Test
    void testGetAll() {
        // Arrange
        List<Hardware> hardwareList = List.of(
                new Hardware(1L, "GPU", 100),
                new Hardware(2L, "CPU", 80),
                new Hardware(3L, "RAM", 60)
        );
        when(hardwareService.getAllHardware()).thenReturn(hardwareList);

        // Act
        ResponseEntity<List<Hardware>> response = hardwareController.getHardware();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(3, response.getBody().size());

        verify(hardwareService, times(1)).getAllHardware();
    }

    @Test
    void testGetByCode_Found() {
        // Arrange
        Hardware hardware = new Hardware(1L, "GPU", 100);
        when(hardwareService.getHardwareById(1)).thenReturn(hardware);

        // Act
        ResponseEntity<Hardware> response = hardwareController.getHardwareById(1);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("GPU", response.getBody().getName());

        verify(hardwareService, times(1)).getHardwareById(1);
    }

    @Test
    void testGetByCode_NotFound() {
        // Arrange
        when(hardwareService.getHardwareById(999)).thenReturn(null);

        // Act + Assert
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> hardwareController.getHardwareById(999));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        verify(hardwareService, times(1)).getHardwareById(999);
    }

    @Test
    void testSave_Success() {
        // Arrange
        HardwareDTO newHardware = new HardwareDTO(null, "SSD", 120, 3L);
        when(hardwareService.saveNewHardware(newHardware)).thenReturn(4);

        // Act
        ResponseEntity<HardwareDTO> response = hardwareController.saveNewHardware(newHardware);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(4L, response.getBody().getId());
        assertEquals("SSD", response.getBody().getName());

        verify(hardwareService, times(1)).saveNewHardware(newHardware);
        verify(hardwareService, never()).hardwareByIdExists(anyInt());
    }

    @Test
    void testSave_Conflict() {
        // Arrange
        HardwareDTO existingHardware = new HardwareDTO(1L, "GPU", 100, 1L);
        when(hardwareService.hardwareByIdExists(1)).thenReturn(true);

        // Act + Assert
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> hardwareController.saveNewHardware(existingHardware));

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());

        verify(hardwareService, times(1)).hardwareByIdExists(1);
        verify(hardwareService, never()).saveNewHardware(any(HardwareDTO.class));
    }

    @Test
    void testUpdate_Success() {
        // Arrange
        HardwareDTO updateRequest = new HardwareDTO(null, "GPU Pro", 150, 1L);
        HardwareDTO updatedHardware = new HardwareDTO(1L, "GPU Pro", 150, 1L);

        when(hardwareService.hardwareByIdExists(1)).thenReturn(true);
        when(hardwareService.updateHardware(updateRequest, 1)).thenReturn(Optional.of(updatedHardware));

        // Act
        ResponseEntity<HardwareDTO> response = hardwareController.updateHardware(updateRequest, 1);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("GPU Pro", response.getBody().getName());
        assertEquals(150, response.getBody().getPrice());

        verify(hardwareService, times(1)).hardwareByIdExists(1);
        verify(hardwareService, times(1)).updateHardware(updateRequest, 1);
    }

    @Test
    void testUpdate_NotFound() {
        // Arrange
        HardwareDTO updateRequest = new HardwareDTO(null, "Ghost", 10, 1L);
        when(hardwareService.hardwareByIdExists(999)).thenReturn(false);

        // Act + Assert
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> hardwareController.updateHardware(updateRequest, 999));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        verify(hardwareService, times(1)).hardwareByIdExists(999);
        verify(hardwareService, never()).updateHardware(any(HardwareDTO.class), anyInt());
    }

    @Test
    void testDelete() {
        // Arrange
        when(hardwareService.hardwareByIdExists(1)).thenReturn(true);
        when(hardwareService.deleteHardwareById(1)).thenReturn(true);

        // Act
        ResponseEntity<?> response = hardwareController.deleteHardware(1);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());

        verify(hardwareService, times(1)).hardwareByIdExists(1);
        verify(hardwareService, times(1)).deleteHardwareById(1);
    }
}
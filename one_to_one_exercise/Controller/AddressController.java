package com.example.one_to_one_exercise.Controller;

import com.example.one_to_one_exercise.Api.ApiResponse;
import com.example.one_to_one_exercise.DTO.AddressDTO;
import com.example.one_to_one_exercise.Service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/address")
public class AddressController {

    private final AddressService addressService;


    @PostMapping("/add")
    public ResponseEntity<?> addAddress(@Valid @RequestBody AddressDTO addressDTO) {
        addressService.addAddress(addressDTO);
        return ResponseEntity.ok(new ApiResponse("Address added successfully"));
    }


    @PutMapping("/update")
    public ResponseEntity<?> updateAddress(@Valid @RequestBody AddressDTO addressDTO) {
        addressService.updateAddress(addressDTO);
        return ResponseEntity.ok(new ApiResponse("Address updated successfully"));
    }


    @DeleteMapping("/delete/{teacherId}")
    public ResponseEntity<?> deleteAddress(@PathVariable Integer teacherId) {
        addressService.deleteAddress(teacherId);
        return ResponseEntity.ok(new ApiResponse("Address deleted successfully"));
    }
}

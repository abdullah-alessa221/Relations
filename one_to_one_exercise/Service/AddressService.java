package com.example.one_to_one_exercise.Service;

import com.example.one_to_one_exercise.Api.ApiException;
import com.example.one_to_one_exercise.DTO.AddressDTO;
import com.example.one_to_one_exercise.Model.Address;
import com.example.one_to_one_exercise.Model.Teacher;
import com.example.one_to_one_exercise.Repository.AddressRepository;
import com.example.one_to_one_exercise.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;


    public void addAddress(AddressDTO dto) {
        Teacher teacher = teacherRepository.getTeacherById(dto.getTeacher_id());
        if (teacher == null) throw new ApiException("Teacher Not Found!");

        Address address = new Address(
                null,
                dto.getArea(),
                dto.getStreet(),
                dto.getBuildingNumber(),
                teacher
        );
        addressRepository.save(address);
    }


    public void updateAddress(AddressDTO dto) {
        Address old = addressRepository.getAddressById(dto.getTeacher_id());
        if (old == null) throw new ApiException("Address Not Found!");

        old.setArea(dto.getArea());
        old.setStreet(dto.getStreet());
        old.setBuildingNumber(dto.getBuildingNumber());
        addressRepository.save(old);
    }


    public void deleteAddress(Integer teacherId) {
        Address address = addressRepository.getAddressById(teacherId);
        if (address == null) throw new ApiException("Address Not Found!");
        addressRepository.delete(address);
    }
}

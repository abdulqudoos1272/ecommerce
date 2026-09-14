package com.qudoos.ecommerce.services;
import com.qudoos.ecommerce.repositories.AddressRepository;
import com.qudoos.ecommerce.repositories.UserRepository;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.List;
import org.springframework.stereotype.Component;
import com.qudoos.ecommerce.dtos.AddressResReqDto;
import com.qudoos.ecommerce.dtos.CreateAddressReqDto;
import com.qudoos.ecommerce.dtos.UpdateAddressReqDto;
import com.qudoos.ecommerce.entities.AddressEntity;
import com.qudoos.ecommerce.entities.UserEntity;

@Component
public class AddressService {
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressService(AddressRepository addressRepository, UserRepository userRepository){
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    public AddressResReqDto create(CreateAddressReqDto createAddressReqDto)throws Exception{
        Long userId=createAddressReqDto.getUserId();
        Optional<UserEntity> existinguser=userRepository.findById(userId);
        if(existinguser.isEmpty()){
            throw new Exception("User not exists");
        }
        String houseNumber=createAddressReqDto.getHouseNumber();
        String street=createAddressReqDto.getStreet();
        String city=createAddressReqDto.getCity();
        String zipCode=createAddressReqDto.getZipCode();
        String country=createAddressReqDto.getCountry();

        AddressEntity addressEntity=new AddressEntity();
        UserEntity userEntity=existinguser.get();

        addressEntity.setHouseNumber(houseNumber);
        addressEntity.setStreet(street);
        addressEntity.setCity(city);
        addressEntity.setZipCode(zipCode);
        addressEntity.setCountry(country);
        addressEntity.setUser(userEntity);
        addressEntity=addressRepository.save(addressEntity);
        return response(addressEntity);
    }

     public List<AddressResReqDto> getAll() {
        return addressRepository.findAll()
                .stream()
                .map(this::response)
                .collect(Collectors.toList());
    }

    public AddressResReqDto getById(Long id) throws Exception{
        Optional<AddressEntity> existingAddress=addressRepository.findById(id);
        if (existingAddress.isEmpty()) {
            throw new Exception("Address Cannot Exists");
        }
        else{
            AddressEntity addressEntity=existingAddress.get();
            return response(addressEntity);
        }
    }
    
    public void delete(long id)throws Exception{
        Optional<AddressEntity> existingAddress=addressRepository.findById(id);
        if(existingAddress.isEmpty()){
            throw new Exception("Address Cannot Exists");
        }
        addressRepository.deleteById(id);
        return;
    }
    
    public AddressResReqDto update(UpdateAddressReqDto updateAddressRedDto)throws Exception{
        Long id=updateAddressRedDto.getId();
        Optional<AddressEntity> existingAddress=addressRepository.findById(id);
        if(existingAddress.isEmpty()){
            throw new Exception("Address Cannot Exists");
        }
        else{
            AddressEntity addressEntity=existingAddress.get();
            String houseNumber=updateAddressRedDto.getHouseNumber();
            String street=updateAddressRedDto.getStreet();
            String city=updateAddressRedDto.getCity();
            String zipCode=updateAddressRedDto.getZipCode();
            String country=updateAddressRedDto.getCountry();
            
            addressEntity.setHouseNumber(houseNumber);
            addressEntity.setStreet(street);
            addressEntity.setCity(city);
            addressEntity.setZipCode(zipCode);
            addressEntity.setCountry(country);
            addressEntity=addressRepository.save(addressEntity);
            return response(addressEntity);
        }
    }
    private AddressResReqDto response(AddressEntity addressEntity){
        AddressResReqDto addressResponseDto=new AddressResReqDto();
        addressResponseDto.setId(addressEntity.getId());
        addressResponseDto.setHomeNumber(addressEntity.getHouseNumber());
        addressResponseDto.setStreet(addressEntity.getStreet());
        addressResponseDto.setCity(addressEntity.getCity());
        addressResponseDto.setZipCode(addressEntity.getZipCode());
        addressResponseDto.setCountry(addressEntity.getCountry());
        addressResponseDto.setCreatedAt(addressEntity.getCreatedAt());
        addressResponseDto.setUpdatedAt(addressEntity.getUpdatedAt());
        addressResponseDto.setUserId(addressEntity.getUser().getId());
        return addressResponseDto;
    }
}

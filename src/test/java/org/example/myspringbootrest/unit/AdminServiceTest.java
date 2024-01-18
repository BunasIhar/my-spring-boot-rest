package org.example.myspringbootrest.unit;

import java.util.Optional;
import org.example.myspringbootrest.BaseJUnitTest;
import org.example.myspringbootrest.dto.AdminDTO;
import org.example.myspringbootrest.model.Person;
import org.example.myspringbootrest.service.impl.AdminServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AdminServiceTest extends BaseJUnitTest {

    @InjectMocks
    private AdminServiceImpl adminService;

    @Test
    void createPerson() {
        Person person = new Person();
        person.setPassword("password");

        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("admin");

        SecurityContextHolder.getContext().setAuthentication(authentication);

        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(peopleRepository.save(any(Person.class))).thenReturn(person);

        adminService.createPerson(person);

        verify(passwordEncoder, times(1)).encode("password");
        verify(peopleRepository, times(1)).save(any(Person.class));
    }


    @Test
    void updatePerson() {
        Person person = new Person();
        person.setId(1L);
        person.setUsername("username");
        person.setPassword("password");

        AdminDTO updatePerson = new AdminDTO();
        updatePerson.setUsername("newUsername");
        updatePerson.setPassword("newPassword");
        updatePerson.setRole("newRole");

        when(peopleRepository.findById(anyLong())).thenReturn(Optional.of(person));
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");

        adminService.updatePerson(1L, updatePerson);

        verify(passwordEncoder, times(1)).encode("newPassword");
        verify(peopleRepository, times(1)).save(any(Person.class));
    }

    @Test
    void deletePerson() {
        adminService.deletePerson(1L);

        verify(peopleRepository, times(1)).deleteById(1L);
    }
}
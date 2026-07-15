package com.codingshuttle.TestingApp.controllers;

import com.codingshuttle.TestingApp.TestContainerConfiguration;
import com.codingshuttle.TestingApp.dto.EmployeeDto;
import com.codingshuttle.TestingApp.entities.Employee;
import com.codingshuttle.TestingApp.repositories.EmployeeRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

//@AutoConfigureWebTestClient(timeout = "100000")
//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@Import(TestContainerConfiguration.class)
class EmployeeControllerTestIT extends AbstractIntegrationTest{


//    @Autowired
//    private EmployeeRepository employeeRepository;
//
//    @BeforeEach
//    void setUp() {
//        employeeRepository.deleteAll();
//    }
//
//    @Test
//    void testGetEmployeeById_success() {
//        Employee savedEmployee = employeeRepository.save(testEmployee);
//        webTestClient.get()
//                .uri("/employees/{id}", savedEmployee.getId())
//                .exchange()
//                .expectStatus().isOk()
//                .expectBody()
//                .jsonPath("$.id").isEqualTo(savedEmployee.getId())
//                .jsonPath("$.email").isEqualTo(savedEmployee.getEmail());
//
////                .value(employeeDto -> {
////                    assertThat(employeeDto.getEmail()).isEqualTo(savedEmployee.getEmail());
////                    assertThat(employeeDto.getId()).isEqualTo(savedEmployee.getId());
////                });
//    }
//
//    @Test
//    void testGetEmployeeById_Failure() {
//        webTestClient.get()
//                .uri("/employees/1")
//                .exchange()
//                .expectStatus().isNotFound();
//    }
//
//    @Test
//    void testCreateNewEmployee_whenEmployeeAlreadyExists_thenThrowException() {
//        Employee savedEmployee = employeeRepository.save(testEmployee);
//
//        webTestClient.post()
//                .uri("/employees")
//                .bodyValue(testEmployeeDto)
//                .exchange()
//                .expectStatus().is5xxServerError();
//    }
//
//    @Test
//    void testCreateNewEmployee_whenEmployeeDoesNotExists_thenCreateEmployee() {
//        webTestClient.post()
//                .uri("/employees")
//                .bodyValue(testEmployeeDto)
//                .exchange()
//                .expectStatus().isCreated()
//                .expectBody()
//                .jsonPath("$.email").isEqualTo(testEmployeeDto.getEmail())
//                .jsonPath("$.name").isEqualTo(testEmployeeDto.getName());
//    }
//
//    @Test
//    void testUpdateEmployee_whenEmployeeDoesNotExists_thenThrowException() {
//        webTestClient.put()
//                .uri("/employees/999")
//                .bodyValue(testEmployeeDto)
//                .exchange()
//                .expectStatus().isNotFound();
//    }
//
//    @Test
//    void testUpdateEmployee_whenAttemptingToUpdateTheEmail_thenThrowException() {
//        Employee savedEmployee = employeeRepository.save(testEmployee);
//        testEmployeeDto.setName("Random Name");
//        testEmployeeDto.setEmail("random@gmail.com");
//
//        webTestClient.put()
//                .uri("/employees/{id}", savedEmployee.getId())
//                .bodyValue(testEmployeeDto)
//                .exchange()
//                .expectStatus().is5xxServerError();
//    }
//
//    @Test
//    void testUpdateEmployee_whenEmployeeIsValid_thenUpdateEmployee() {
//        Employee savedEmployee = employeeRepository.save(testEmployee);
//        testEmployeeDto.setName("Random Name");
//        testEmployeeDto.setSalary(250L);
//
//        webTestClient.put()
//                .uri("/employees/{id}", savedEmployee.getId())
//                .bodyValue(testEmployeeDto)
//                .exchange()
//                .expectStatus().isOk()
//                .expectBody(EmployeeDto.class)
//                .isEqualTo(testEmployeeDto);
//    }
//
//    @Test
//    void testDeleteEmployee_whenEmployeeDoesNotExists_thenThrowException() {
//        webTestClient.delete()
//                .uri("/employees/1")
//                .exchange()
//                .expectStatus().isNotFound();
//    }
//
//    @Test
//    void testDeleteEmployee_whenEmployeeExists_thenDeleteEmployee() {
//        Employee savedEmployee = employeeRepository.save(testEmployee);
//
//        webTestClient.delete()
//                .uri("/employees/{id}", savedEmployee.getId())
//                .exchange()
//                .expectStatus().isNoContent()
//                .expectBody(Void.class);
//
//        webTestClient.delete()
//                .uri("/employees/{id}", savedEmployee.getId())
//                .exchange()
//                .expectStatus().isNotFound();
//    }

    // ********************************************* Starting my code from here **************************

//    @Autowired
//    private WebTestClient webTestClient;

    @Autowired
    private EmployeeRepository employeeRepository;

//    private Employee testEmployee;
//
//    private EmployeeDto testEmployeeDto;

//    @BeforeEach
//    void setUp() {
//        testEmployee = Employee.builder()
//                .id(1L)
//                .email("abhi@gmail.com")
//                .name("Abhi")
//                .salary(200L)
//                .build();
//        testEmployeeDto = EmployeeDto.builder()
//                .id(1L)
//                .email("abhi@gmail.com")
//                .name("Abhi")
//                .salary(200L)
//                .build();
//        employeeRepository.deleteAll();
//    }

    @Test
    void testGetEmployeeById_success() {
        Employee savedEmployee = employeeRepository.save(testEmployee);

        webTestClient.get()
                .uri("/employees/{id}", savedEmployee.getId())
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(savedEmployee.getId())
                .jsonPath("$.email").isEqualTo(savedEmployee.getEmail());
//                .isEqualTo(testEmployeeDto);
//                .value(employeeDto -> {
//                    assertThat(employeeDto.getEmail()).isEqualTo(savedEmployee.getEmail());
//                    assertThat(emloyeeDto.getId()).isEqualTo(savedEmployee, getId());
//                });

    }

    @Test
    void testGetEmployeeById_Failure() {
        webTestClient.get()
                .uri("/employees/1")
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testCreateNewEmployee_whenEmployeeAlreadyExists_thenThrowException() {
        Employee savedEmployee = employeeRepository.save(testEmployee);

        webTestClient.post()
                .uri("/employees")
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().is5xxServerError();
    }

    @Test
    void testCreateNewEmployee_whenEmployeeDoesNotExists_thenCreateEmployee() {
        webTestClient.post()
                .uri("/employees")
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.email").isEqualTo(testEmployeeDto.getEmail())
                .jsonPath("$.name").isEqualTo(testEmployeeDto.getName());
    }

    @Test
    void testUpdateEmployee_whenEmployeeDoesNotExists_thenThrowException() {
        webTestClient.put()
                .uri("/employees/999")
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testUpdateEmployee_whenAttemptingToUpdateTheEmail_thenThrowException() {
        Employee savedEmployee = employeeRepository.save(testEmployee);
        testEmployeeDto.setName("Random name");
        testEmployeeDto.setEmail("random@gmail.com");

        webTestClient.put()
                .uri("/employees/{id}", savedEmployee.getId())
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().is5xxServerError();
    }

    @Test
    void testUpdateEmployee_whenEmployeeIsValid_thenUpdateEmployee() {
        Employee savedEmployee = employeeRepository.save(testEmployee);
        testEmployeeDto.setName("Random name");
        testEmployeeDto.setSalary(250L);

        webTestClient.put()
                .uri("/employees/{id}", savedEmployee.getId())
                .bodyValue(testEmployeeDto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(EmployeeDto.class)
                .isEqualTo(testEmployeeDto);
    }

    @Test
    void testDeleteEmployee_whenEmployeeDoesNotExists_thenThrowException() {
        webTestClient.delete()
                .uri("/employees/1")
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void testDeleteEmployee_whenEmployeeExists_thenDeleteEmployee() {
        Employee savedEmployee = employeeRepository.save(testEmployee);

        webTestClient.delete()
                .uri("/emoloyees/{id}", savedEmployee.getId())
                .exchange()
                .expectStatus().isNoContent()
                .expectBody(Void.class);
    }

}

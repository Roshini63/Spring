package com.springbatchnew.process;

import com.springbatchnew.dto.StudentDto;
import com.springbatchnew.entity.Student;
import com.springbatchnew.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import org.springframework.batch.infrastructure.item.Chunk;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentItemWriterTest {

    @Mock
    private StudentRepository studentRepo;

    @Mock
    private StudentAddressRepository studentAddressRepo;

    @InjectMocks
    private StudentItemWriter writer;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testWrite_shouldSaveStudentAndAddressWithRelationship() {

        // ✅ Arrange
        StudentDto studentDto = new StudentDto("S1", "Ajay", "9876543210");
        AddressDto addressDto = new AddressDto("S1", "MG Road", "Bangalore");

        StudentAddressDto dto = new StudentAddressDto(studentDto, addressDto);

        Chunk<StudentAddressDto> chunk = new Chunk<>();
        chunk.add(dto);

        // ✅ Act
        writer.write(chunk);

        // ✅ Assert Student Save
        ArgumentCaptor<Student> studentCaptor = ArgumentCaptor.forClass(Student.class);
        verify(studentRepo, times(1)).save(studentCaptor.capture());

        Student savedStudent = studentCaptor.getValue();

        assertEquals("S1", savedStudent.getExternalId());
        assertEquals("Ajay", savedStudent.getName());
        assertEquals("9876543210", savedStudent.getPhoneNumber());

        // ✅ Assert relationship
        Address savedAddress = savedStudent.getAddress();

        assertNotNull(savedAddress);
        assertEquals("MG Road", savedAddress.getStreet());
        assertEquals("Bangalore", savedAddress.getCity());

        // ✅ Bidirectional check
        assertEquals(savedStudent, savedAddress.getStudent());

        // ✅ Assert StudentAddress save
        ArgumentCaptor<StudentAddress> saCaptor =
                ArgumentCaptor.forClass(StudentAddress.class);

        verify(studentAddressRepo, times(1)).save(saCaptor.capture());

        StudentAddress savedSA = saCaptor.getValue();

        assertEquals("S1", savedSA.getExternalId());
        assertEquals("Ajay", savedSA.getName());
        assertEquals("MG Road", savedSA.getStreet());
    }

    @Test
    void testWrite_multipleRecords_shouldSaveAll() {

        // ✅ Arrange
        StudentDto s1 = new StudentDto("S1", "Ajay", "111");
        StudentDto s2 = new StudentDto("S2", "Meena", "222");

        AddressDto a1 = new AddressDto("S1", "Street1", "City1");
        AddressDto a2 = new AddressDto("S2", "Street2", "City2");

        Chunk<StudentAddressDto> chunk = new Chunk<>();
        chunk.add(new StudentAddressDto(s1, a1));
        chunk.add(new StudentAddressDto(s2, a2));

        // ✅ Act
        writer.write(chunk);

        // ✅ Assert call count
        verify(studentRepo, times(2)).save(any(Student.class));
        verify(studentAddressRepo, times(2)).save(any(StudentAddress.class));
    }

    @Test
    void testWrite_emptyChunk_shouldNotSaveAnything() {

        // ✅ Arrange
        Chunk<StudentAddressDto> chunk = new Chunk<>();

        // ✅ Act
        writer.write(chunk);

        // ✅ Assert no interaction
        verifyNoInteractions(studentRepo);
        verifyNoInteractions(studentAddressRepo);
    }
}
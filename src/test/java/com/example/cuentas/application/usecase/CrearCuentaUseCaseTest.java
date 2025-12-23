    package com.example.cuentas.application.usecase;

    import com.example.cuentas.application.dto.CuentaDTO;
    import com.example.cuentas.application.port.ClienteRepositoryPort;
    import com.example.cuentas.application.port.CuentaRepositoryPort;
    import com.example.cuentas.domain.Cliente;
    import com.example.cuentas.domain.CuentaBancaria;
    import com.example.cuentas.domain.VO.Dni;
    import org.junit.jupiter.api.BeforeEach;
    import org.junit.jupiter.api.Test;
    import org.junit.jupiter.api.extension.ExtendWith;
    import org.mockito.ArgumentCaptor;
    import org.mockito.Mock;
    import org.mockito.junit.jupiter.MockitoExtension;

    import java.time.LocalDate;
    import java.util.Optional;

    import static org.junit.jupiter.api.Assertions.*;
    import static org.mockito.ArgumentMatchers.any;
    import static org.mockito.Mockito.*;

    @ExtendWith(MockitoExtension.class)
    public class CrearCuentaUseCaseTest {

        @Mock
        private ClienteRepositoryPort clienteRepository;

        @Mock
        private CuentaRepositoryPort cuentaRepository;

        private CrearCuentaUseCase crearCuentaUseCase;

        @BeforeEach
        void setUp() {
            crearCuentaUseCase = new CrearCuentaUseCase(clienteRepository, cuentaRepository);
        }

        @Test
        void crearCuentaClienteExistenteTest() {
            String dniCliente = "11111111A";
            String tipoCuenta = "NORMAL";
            double totalInicial = 150000.0;

            Cliente clienteExistente = new Cliente(dniCliente, "Juan", "Pérez", "López",
                    LocalDate.of(1959, 9, 12));

            when(clienteRepository.findByDni(new Dni(dniCliente))).thenReturn(Optional.of(clienteExistente));

            CuentaBancaria cuentaGuardada = CuentaBancaria.crear(dniCliente, tipoCuenta, totalInicial);
            when(cuentaRepository.insertCuenta(any(CuentaBancaria.class))).thenReturn(cuentaGuardada);

            CuentaDTO resultado = crearCuentaUseCase.ejecutar(dniCliente, tipoCuenta, totalInicial);

            assertNotNull(resultado);
            assertEquals(dniCliente, resultado.getDniCliente());
            assertEquals(tipoCuenta, resultado.getTipoCuenta());
            assertEquals(totalInicial, resultado.getTotal());

            verify(clienteRepository, never()).insertCliente(any(Cliente.class));
            verify(cuentaRepository, times(1)).insertCuenta(any(CuentaBancaria.class));
        }

        @Test
        void crearCuentaClienteNuevoTest() {
            String dniCliente = "99999999Z";
            String tipoCuenta = "NORMAL";
            double totalInicial = 1000.0;

            when(clienteRepository.findByDni(new Dni(dniCliente))).thenReturn(Optional.empty());

            Cliente nuevoCliente = new Cliente(dniCliente, "NOMBRE POR DEFECTO", "APELLIDO POR DEFECTO",
                    "APELLIDO POR DEFECTO", LocalDate.now().minusYears(18));
            when(clienteRepository.insertCliente(any(Cliente.class))).thenReturn(nuevoCliente);

            CuentaBancaria cuenta = CuentaBancaria.crear(dniCliente, tipoCuenta, totalInicial);
            when(cuentaRepository.insertCuenta(any(CuentaBancaria.class))).thenReturn(cuenta);

            CuentaDTO resultado = crearCuentaUseCase.ejecutar(dniCliente, tipoCuenta, totalInicial);

            assertNotNull(resultado);
            assertEquals(dniCliente, resultado.getDniCliente());
            assertEquals(tipoCuenta, resultado.getTipoCuenta());
            assertEquals(totalInicial, resultado.getTotal());

            verify(clienteRepository, times(1)).insertCliente(any(Cliente.class));
            verify(cuentaRepository, times(1)).insertCuenta(any(CuentaBancaria.class));

            ArgumentCaptor<Cliente> clienteCaptor = ArgumentCaptor.forClass(Cliente.class);
            verify(clienteRepository).insertCliente(clienteCaptor.capture());

            Cliente clienteCreado = clienteCaptor.getValue();
            assertEquals(dniCliente, clienteCreado.getDni().getValor());
            assertEquals("NOMBRE POR DEFECTO", clienteCreado.getNombre());
            assertEquals("APELLIDO POR DEFECTO", clienteCreado.getApellido1());
            assertEquals("APELLIDO POR DEFECTO", clienteCreado.getApellido2());
        }

        @Test
        void crearCuentaTotalNegativoTest() {
            String dniCliente = "11111111A";
            String tipoCuenta = "NORMAL";
            double totalNegativo = -1000.0;

            Cliente cliente = new Cliente(dniCliente, "Juan", "Pérez", "López",
                    LocalDate.of(1959, 9, 12));

            when(clienteRepository.findByDni(new Dni(dniCliente))).thenReturn(Optional.of(cliente));

            assertThrows(IllegalArgumentException.class,
                    () -> crearCuentaUseCase.ejecutar(dniCliente, tipoCuenta, totalNegativo));

            verify(cuentaRepository, never()).insertCuenta(any());
        }

        @Test
        void crearCuentaDniInvalidoTest() {
            String dniCliente = "123";
            String tipoCuenta = "NORMAL";
            double totalInicial = 1000.0;

            assertThrows(IllegalArgumentException.class,
                    () -> crearCuentaUseCase.ejecutar(dniCliente, tipoCuenta, totalInicial));

            verify(clienteRepository, never()).findByDni(any());
            verify(cuentaRepository, never()).insertCuenta(any());
        }

        @Test
        void crearCuentaTipoCuentaInvalidoTest() {
            String dniCliente = "11111111A";
            String tipoCuenta = "INVALIDO";
            double totalInicial = 1000.0;

            assertThrows(IllegalArgumentException.class,
                    () -> crearCuentaUseCase.ejecutar(dniCliente, tipoCuenta, totalInicial));

            verify(clienteRepository, times(1)).findByDni(any());
            verify(cuentaRepository, never()).insertCuenta(any());
        }

        @Test
        void crearCuentaTotalCeroTest() {
            String dniCliente = "11111111A";
            String tipoCuenta = "NORMAL";
            double totalCero = 0.0;

            Cliente cliente = new Cliente(dniCliente, "Juan", "Pérez", "López",
                    LocalDate.of(1959, 9, 12));

            when(clienteRepository.findByDni(new Dni(dniCliente)))
                    .thenReturn(Optional.of(cliente));

            CuentaBancaria cuenta = CuentaBancaria.crear(dniCliente, tipoCuenta, totalCero);
            when(cuentaRepository.insertCuenta(any(CuentaBancaria.class))).thenReturn(cuenta);

            CuentaDTO resultado = crearCuentaUseCase.ejecutar(dniCliente, tipoCuenta, totalCero);

            assertNotNull(resultado);
            assertEquals(0.0, resultado.getTotal());
            verify(cuentaRepository, times(1)).insertCuenta(any(CuentaBancaria.class));
        }

        @Test
        void crearCuentaIdGeneradoTest() {
            String dniCliente = "11111111A";
            String tipoCuenta = "NORMAL";
            double totalInicial = 1000.0;

            Cliente cliente = new Cliente(dniCliente, "Juan", "Pérez", "López",
                    LocalDate.of(1959, 9, 12));

            when(clienteRepository.findByDni(new Dni(dniCliente))).thenReturn(Optional.of(cliente));

            CuentaBancaria cuenta = CuentaBancaria.crear(dniCliente, tipoCuenta, totalInicial);

            when(cuentaRepository.insertCuenta(any(CuentaBancaria.class))).thenReturn(cuenta);

            CuentaDTO resultado = crearCuentaUseCase.ejecutar(dniCliente, tipoCuenta, totalInicial);
            assertNotNull(resultado);
        }
    }

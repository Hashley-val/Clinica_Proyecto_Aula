import java.util.Scanner;

public class Clinica
{
    static String[] tratamientos =
            {"Ortodoncia", "Endodoncia", "Extracción", "Limpieza", "Resinas", "Cirugía", "Aplicación de flúor", "Coronas", "Rayos X", "Curaciones"};
    static int[] precios = {15000, 2500, 700, 500, 800, 5000, 150, 4500, 800, 400};

    static final int CAPACIDAD = 5;
    static String[] nombresPacientes = new String[CAPACIDAD];
    static int[] edadesPacientes = new int[CAPACIDAD];
    static String[] correosPacientes = new String[CAPACIDAD];
    static String[] passwordsPacientes = new String[CAPACIDAD];
    static int totalPacientes = 0;

    static String[] fechasCitas = {
            "19/11/2026 - 10:00 hrs",
            "20/11/2026 - 12:00 hrs",
            "21/11/2026 - 16:00 hrs",
            "22/11/2026 - 11:00 hrs",
            "23/11/2026 - 17:00 hrs"
    };
    static String[] pacientesCitas = new String[CAPACIDAD];
    static String[] motivosCitas = new String[CAPACIDAD];
    static boolean[] ocupadosCitas = new boolean[CAPACIDAD];
    static int totalCitasAgendadas = 0;

    static String[][] calendario =
            {
                    {" [1] ", " [2] ", " [3] ", " [4] ", " [5] ", " [6] ", " [7] "},
                    {" [8] ", " [9] ", "[10] ", "[11] ", "[12] ", "[13] ", "[14] "},
                    {"[15] ", "[16] ", "[17] ", "[18] ", "[19] ", "[20] ", "[21] "},
                    {"[22] ", "[23] ", "[24] ", "[25] ", "[26] ", "[27] ", "[28] "},
                    {"[29] ", "[30] ", "[31] ", "  -  ", "  -  ", "  -  ", "  -  "}
            };

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int opcPrincipal = 0;

        while (opcPrincipal != 4)
        {
            System.out.println("========================================");
            System.out.println("      DENTAL CONNECT - BIENVENIDO       ");
            System.out.println("========================================");
            System.out.println("Cuidamos de ti y de tu sonrisa ");
            System.out.println("----------------------------------------");
            System.out.println(" ");
            System.out.println("Elige una opción: ");
            System.out.println("1. Visor Público");
            System.out.println("2. Registrarse");
            System.out.println("3. Iniciar sesión");
            System.out.println("4. Salir");
            System.out.print("Opción: ");

            opcPrincipal = scanner.nextInt();
            scanner.nextLine();

            switch (opcPrincipal)
            {
                case 1:
                    MenuPublico(scanner);
                    break;
                case 2:
                    MenuRegistro(scanner);
                    break;
                case 3:
                    MenuInicioSesion(scanner);
                    break;
                case 4:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }

    private static void MenuInicioSesion(Scanner scanner)
    {
        System.out.println(" ");
        System.out.println( " ============ INICIO DE SESIÓN =========== ");
        System.out.println(" ------------------------------------------ ");
        System.out.println(" ");
        System.out.println(" ===== SELECCIONE UNA OPCIÓN =====");
        System.out.println("1. Paciente");
        System.out.println("2. Doctor");
        System.out.print("Elige una opción: ");
        System.out.println(" ");

        int tipoUsuario = scanner.nextInt();
        scanner.nextLine();

        if (tipoUsuario == 1)
        {
            System.out.println(" ===== PACIENTE ===== ");
            System.out.println(" ---------------------------- ");
            System.out.print("Ingresa Correo Electrónico: ");
            String correoIngresado = scanner.nextLine();
            System.out.print("Ingrese su contraseña: ");
            String passwordIngresado = scanner.nextLine();
            System.out.println(" ");

            boolean loginExitoso = false;
            for (int i = 0; i < totalPacientes; i++)
            {
                if (correosPacientes[i].equals(correoIngresado) && passwordsPacientes[i].equals(passwordIngresado))
                {
                    loginExitoso = true;
                    System.out.println("¡Bienvenido de nuevo, " + nombresPacientes[i] + "!");
                    break;
                }
            }

            if (loginExitoso)
            {
                menuPaciente(scanner);
            }
            else
            {
                System.out.println("Error: Correo o contraseña incorrectos, o usuario no registrado.");
                System.out.println("Por favor, ve a la opción '2. Registrarse' en el menú principal.");
            }
        }
        else if (tipoUsuario == 2)
        {
            System.out.println(" ===== DOCTOR ===== ");
            System.out.println(" -------------------- ");
            System.out.println(" ");
            System.out.print("Ingresa tu Nombre(s) y apellidos: ");
            String nombreDoctor = scanner.nextLine();
            System.out.print("Ingresa Cédula Profesional: ");
            String cedulaDoctor = scanner.nextLine();
            System.out.print("Ingresa Correo Electrónico: ");
            String correoDoctor = scanner.nextLine();
            System.out.print("Ingrese su contraseña: ");
            String passwordDoctor = scanner.nextLine();
            System.out.println(" ");

            System.out.println(" Bienvenido Dr(a) " + nombreDoctor + " (Cédula: " + cedulaDoctor + ")!");
            MenuDoctor(scanner);
        }
        else
        {
            System.out.println(" Opción no válida. ");
        }
    }

    private static void MenuDoctor(Scanner scanner)
    {
        int opcionDoctor = 0;
        while (opcionDoctor != 5)
        {
            System.out.println(" ");
            System.out.println(" ====================================== ");
            System.out.println("      MENÚ DE ADMINISTRACIÓN - DOCTOR   ");
            System.out.println(" ====================================== ");
            System.out.println(" ");
            System.out.println(" Elige una opción: ");
            System.out.println(" ");
            System.out.println("1. Ver Citas Registradas y Fechas Ocupadas");
            System.out.println("2. Expediente Digital de Pacientes");
            System.out.println("3. Ordenar Pacientes Registrados (Método Burbuja)");
            System.out.println("4. Catálogo de Servicios y Precios");
            System.out.println("5. Cerrar Sesión ");
            System.out.print("Opción: ");

            opcionDoctor = scanner.nextInt();
            scanner.nextLine();

            switch (opcionDoctor)
            {
                case 1:
                    System.out.println("          ======== CITAS REGISTRADAS =======          ");
                    System.out.println(" ---------------------------------------------------- ");
                    boolean hayCitas = false;
                    for (int i = 0; i < CAPACIDAD; i++)
                    {
                        if (ocupadosCitas[i])
                        {
                            hayCitas = true;
                            System.out.println("Fecha/Hora: " + fechasCitas[i]);
                            System.out.println("Paciente: " + pacientesCitas[i]);
                            System.out.println("Motivo: " + motivosCitas[i]);
                            System.out.println("--------------------------------------------------");
                        }
                    }
                    if (!hayCitas)
                    {
                        System.out.println("No hay citas agendadas todavía.");
                    }
                    break;
                case 2:
                    System.out.println(" ======= EXPEDIENTE DIGITAL DE PACIENTES =======");
                    if (totalPacientes == 0)
                    {
                        System.out.println("No hay pacientes registrados.");
                    }
                    else
                    {
                        for (int i = 0; i < totalPacientes; i++)
                        {
                            System.out.println("Paciente #" + (i + 1) + ": " + nombresPacientes[i]);
                            System.out.println("Edad: " + edadesPacientes[i] + " | Correo: " + correosPacientes[i]);
                            System.out.println("--------------------------------------------------");
                        }
                    }
                    break;
                case 3:
                    // Ordenamiento Burbuja para pacientes registrados (Solo visible para el doctor)
                    if (totalPacientes < 2)
                    {
                        System.out.println("No hay suficientes pacientes para ordenar.");
                        break;
                    }

                    for (int i = 0; i < totalPacientes - 1; i++)
                    {
                        for (int j = 0; j < totalPacientes - 1 - i; j++)
                        {
                            if (nombresPacientes[j].compareToIgnoreCase(nombresPacientes[j + 1]) > 0)
                            {
                                String auxNombre = nombresPacientes[j];
                                nombresPacientes[j] = nombresPacientes[j + 1];
                                nombresPacientes[j + 1] = auxNombre;

                                int auxEdad = edadesPacientes[j];
                                edadesPacientes[j] = edadesPacientes[j + 1];
                                edadesPacientes[j + 1] = auxEdad;

                                String auxCorreo = correosPacientes[j];
                                correosPacientes[j] = correosPacientes[j + 1];
                                correosPacientes[j + 1] = auxCorreo;

                                String auxPass = passwordsPacientes[j];
                                passwordsPacientes[j] = passwordsPacientes[j + 1];
                                passwordsPacientes[j + 1] = auxPass;
                            }
                        }
                    }
                    System.out.println("¡Pacientes ordenados alfabéticamente con éxito!");
                    break;
                case 4:
                    System.out.println(" ======= CATÁLOGO DE SERVICIOS Y PRECIOS =======");
                    for (int i = 0; i < tratamientos.length; i++)
                    {
                        System.out.println((i + 1) + ". " + tratamientos[i] + " - $" + precios[i]);
                    }
                    break;
                case 5:
                    System.out.println("Cerrando sesión de doctor...");
                    break;
                default:
                    System.out.println("Opción incorrecta... Intente nuevamente");
            }
        }
    }

    private static void menuPaciente(Scanner scanner)
    {
        int opcionPaciente = 0;
        while (opcionPaciente != 2)
        {
            System.out.println(" ");
            System.out.println(" =================================== ");
            System.out.println("             MENÚ PRINCIPAL    ");
            System.out.println(" =================================== ");
            System.out.println(" ");
            System.out.println(" Elige una opción: ");
            System.out.println("1. Agenda y Citas");
            System.out.println("2. Cerrar Sesión");
            System.out.println(" ");

            opcionPaciente = scanner.nextInt();
            scanner.nextLine();

            switch (opcionPaciente)
            {
                case 1:
                    menuCitas(scanner);
                    break;
                case 2:
                    System.out.println("Cerrando sesión...");
                    break;
                default:
                    System.out.println(" ");
                    System.out.println("Opción no válida.");
            }
        }
    }

    private static void menuCitas(Scanner scanner)
    {
        int opcionCita = 0;

        while (opcionCita != 4)
        {
            System.out.println(" ");
            System.out.println("========= GESTIÓN DE AGENDA Y CITAS ==========");
            System.out.println(" ");
            System.out.println(" Elige una opción: ");
            System.out.println(" 1. Ver Calendario");
            System.out.println(" 2. Reservar Cita ");
            System.out.println(" 3. Ver mis Citas Agendadas");
            System.out.println(" 4. Regresar al menú");
            System.out.print("Opción: ");

            opcionCita = scanner.nextInt();
            scanner.nextLine();

            switch (opcionCita)
            {
                case 1:
                    System.out.print(" ");
                    System.out.println("====== CALENDARIO DE CITAS  ======");
                    System.out.println(" Lun   Mar   Mié   Jue   Vie   Sáb   Dom");
                    System.out.println("----------------------------------------");

                    for (int i = 0; i < calendario.length; i++)
                    {
                        for (int j = 0; j < calendario[i].length; j++)
                        {
                            System.out.print(calendario[i][j] + " ");
                        }
                        System.out.println();
                    }
                    System.out.println("----------------------------------------");
                    break;
                case 2:
                    if (totalCitasAgendadas == CAPACIDAD)
                    {
                        System.out.println("Lo sentimos, la agenda de fechas y horarios está llena.");
                        break;
                    }

                    System.out.println("==== RESERVAR CITA POR FECHA Y HORA ====");
                    System.out.print("Ingresa tu Correo Electrónico (para verificar registro): ");
                    String correoVerifica = scanner.nextLine();
                    System.out.print("Ingresa tu Contraseña: ");
                    String passVerifica = scanner.nextLine();

                    boolean registrado = false;
                    String nombrePacienteEncontrado = "";
                    for (int i = 0; i < totalPacientes; i++)
                    {
                        if (correosPacientes[i].equals(correoVerifica) && passwordsPacientes[i].equals(passVerifica))
                        {
                            registrado = true;
                            nombrePacienteEncontrado = nombresPacientes[i];
                            break;
                        }
                    }

                    if (!registrado)
                    {
                        System.out.println("\n[AVISO]: No estás registrado en el sistema.");
                        System.out.println("Por favor, regístrate en el menú principal antes de agendar una cita.");
                        break;
                    }

                    System.out.println("\nFechas y horarios disponibles:");
                    for (int i = 0; i < CAPACIDAD; i++)
                    {
                        String estado = ocupadosCitas[i] ? "OCUPADO" : "DISPONIBLE";
                        System.out.println((i + 1) + ". " + fechasCitas[i] + " - " + estado);
                    }

                    System.out.print("Selecciona el número de la fecha deseada: ");
                    if (!scanner.hasNextInt())
                    {
                        System.out.println("Entrada no válida.");
                        scanner.nextLine();
                        break;
                    }
                    int seleccion = scanner.nextInt();
                    scanner.nextLine();

                    if (seleccion < 1 || seleccion > CAPACIDAD)
                    {
                        System.out.println("Selección no válida.");
                        break;
                    }

                    int posicion = seleccion - 1;
                    if (ocupadosCitas[posicion])
                    {
                        System.out.println("¡Lo siento! Esta fecha y hora ya se encuentra OCUPADA.");
                    }
                    else
                    {
                        System.out.print("Ingresa el motivo de la consulta: ");
                        String motivo = scanner.nextLine();

                        pacientesCitas[posicion] = nombrePacienteEncontrado;
                        motivosCitas[posicion] = motivo;
                        ocupadosCitas[posicion] = true;
                        totalCitasAgendadas++;

                        System.out.println("¡Cita reservada con éxito!");
                        System.out.println("Fecha bloqueada: " + fechasCitas[posicion]);
                    }
                    break;
                case 3:
                    System.out.println(" ====== MIS CITAS AGENDADAS ======");
                    boolean encontradas = false;
                    for (int k = 0; k < CAPACIDAD; k++)
                    {
                        if (ocupadosCitas[k])
                        {
                            encontradas = true;
                            System.out.println("- Fecha y Hora: " + fechasCitas[k] + " | Motivo: " + motivosCitas[k]);
                        }
                    }
                    if (!encontradas)
                    {
                        System.out.println("No tienes citas registradas.");
                    }
                    break;
                case 4:
                    System.out.println("Regresando...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    private static void MenuRegistro(Scanner scanner)
    {
        System.out.println(" ");
        System.out.println(" ====== REGISTRO ======");
        System.out.println(" --------------------------------");
        System.out.println(" ");
        System.out.print("Ingresa tu Nombre(s): ");
        String nombres = scanner.nextLine();
        System.out.println(" ");
        System.out.print("Ingresa tus Apellidos: ");
        String apellidos = scanner.nextLine();
        System.out.println(" ");
        System.out.print("Ingresa tu edad: ");
        if (!scanner.hasNextInt())
        {
            System.out.println("Edad no válida.");
            scanner.nextLine();
            return;
        }
        int edad = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingresa tu fecha de nacimiento (DD/MM/AAAA): ");
        String fechaNacimiento = scanner.nextLine();
        System.out.println(" ");
        System.out.print("Ingresa Correo Electrónico: ");
        String correo = scanner.nextLine();
        System.out.println(" ");
        System.out.print("Ingresa una contraseña: ");
        String password = scanner.nextLine();
        System.out.println(" ");
        System.out.print("Confirmación de contraseña: ");
        String confirmarPassword = scanner.nextLine();
        System.out.println(" ");

        if (password.equals(confirmarPassword))
        {
            if (totalPacientes < CAPACIDAD)
            {
                nombresPacientes[totalPacientes] = nombres + " " + apellidos;
                edadesPacientes[totalPacientes] = edad;
                correosPacientes[totalPacientes] = correo;
                passwordsPacientes[totalPacientes] = password;
                totalPacientes++;

                System.out.println(" ");
                System.out.println("¡Registro exitoso! Bienvenido a DentalConnect, " + nombres + " " + apellidos + ".");
                System.out.println(" ");
            }
            else
            {
                System.out.println("Límite de registros alcanzado.");
            }
        }
        else
        {
            System.out.println(" ");
            System.out.println("Error: Las contraseñas no coinciden. Intenta registrarte de nuevo.");
            System.out.println(" ");
        }
    }

    private static void MenuPublico(Scanner scanner)
    {
        int opcion = 0;
        while (opcion != 3)
        {
            System.out.println(" ");
            System.out.println("======== VISOR PÚBLICO ========");
            System.out.println("----------------------");
            System.out.print("Elige una opción: ");
            System.out.println(" ");
            System.out.println("1. Ver Ubicación del Consultorio");
            System.out.println("2. Ver Catálogo de Servicios y Precios");
            System.out.println("3. Regresar");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion)
            {
                case 1:
                    System.out.println(" ");
                    System.out.println("   ======== UBICACIÓN ========   ");
                    System.out.println(" ------------------------------- ");
                    System.out.println("Avenida Chiapas N. 388, Ecatepec.");
                    System.out.println(" ");
                    break;
                case 2:
                    System.out.println(" ");
                    System.out.println(" ==== CATÁLOGO DE SERVICIOS Y PRECIOS ==== ");
                    System.out.println(" ----------------------------------------- ");
                    ordenarBurbujaPorPrecio();
                    imprimirCatalogoOrdenado();
                    break;
                case 3:
                    System.out.println("Regresando...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
    private static void ordenarBurbujaPorPrecio()
    {
        int auxPrecio = 0;
        String auxTratamiento = "";

        for (int x = 0; x < precios.length; x++)
        {
            for (int y = x + 1; y < precios.length; y++)
            {
                if (precios[x] > precios[y])
                {
                    auxPrecio = precios[x];
                    precios[x] = precios[y];
                    precios[y] = auxPrecio;

                    auxTratamiento = tratamientos[x];
                    tratamientos[x] = tratamientos[y];
                    tratamientos[y] = auxTratamiento;
                }
            }
        }
    }
    private static void imprimirCatalogoOrdenado()
    {
        System.out.println("----------------------------------------");
        System.out.println("TRATAMIENTO              | PRECIO");
        System.out.println("----------------------------------------");
        for (int x = 0; x < precios.length; x++)
        {
            System.out.printf("%-25s | $%d\n", tratamientos[x], precios[x]);
        }
        System.out.println("----------------------------------------");
    }
}

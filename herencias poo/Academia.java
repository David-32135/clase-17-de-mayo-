import java.util.ArrayList;

public class Academia {
    private ArrayList<Alumno> alumnos;

    public Academia() {
        alumnos = new ArrayList<>();
    }

    public boolean inscribirAlumno(Alumno alumno) {
        for (Alumno a : alumnos) {
            if (a.getCarnet().equalsIgnoreCase(alumno.getCarnet())) {
                return false;
            }
        }
        alumnos.add(alumno);
        return true;
    }

    public void listarAlumnos() {
        if (alumnos.isEmpty()) {
            System.out.println("\nNo hay alumnos registrados.");
            return;
        }

        System.out.println("\n===== LISTADO DE ALUMNOS =====");
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
    }

    public Alumno buscarAlumno(String carnet) {
        for (Alumno alumno : alumnos) {
            if (alumno.getCarnet().equalsIgnoreCase(carnet)) {
                return alumno;
            }
        }
        return null;
    }
}

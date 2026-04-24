interface GamingBoothState {
    void reserve(GamingBooth booth, String playerName);
    void startSession(GamingBooth booth, int minutes);
    void finishSession(GamingBooth booth);
    void clean(GamingBooth booth);
    void reportFailure(GamingBooth booth);
    String getName();
}

class GamingBooth {
    private GamingBoothState currentState;
    private final String boothCode;
    private String playerName;
    private int sessionMinutes;

    public GamingBooth(String boothCode) {
        this.boothCode = boothCode;
        this.currentState = new AvailableState();
        this.playerName = "Sin jugador asignado";
        this.sessionMinutes = 0;
    }

    public void setState(GamingBoothState state) {
        this.currentState = state;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public void setSessionMinutes(int sessionMinutes) {
        this.sessionMinutes = sessionMinutes;
    }

    public String getBoothCode() {
        return boothCode;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getSessionMinutes() {
        return sessionMinutes;
    }

    public void reserve(String playerName) {
        currentState.reserve(this, playerName);
    }

    public void startSession(int minutes) {
        currentState.startSession(this, minutes);
    }

    public void finishSession() {
        currentState.finishSession(this);
    }

    public void clean() {
        currentState.clean(this);
    }

    public void reportFailure() {
        currentState.reportFailure(this);
    }

    public void showStatus() {
        System.out.println("--------------------------------------");
        System.out.println("Cabina: " + boothCode);
        System.out.println("Jugador: " + playerName);
        System.out.println("Minutos de sesión: " + sessionMinutes);
        System.out.println("Estado actual: " + currentState.getName());
        System.out.println("--------------------------------------");
    }
}

class AvailableState implements GamingBoothState {
    public void reserve(GamingBooth booth, String playerName) {
        booth.setPlayerName(playerName);
        booth.setState(new ReservedState());
        System.out.println("Reserva creada correctamente para " + playerName + ".");
    }

    public void startSession(GamingBooth booth, int minutes) {
        System.out.println("No se puede iniciar una sesión sin una reserva previa.");
    }

    public void finishSession(GamingBooth booth) {
        System.out.println("No hay ninguna sesión activa para finalizar.");
    }

    public void clean(GamingBooth booth) {
        System.out.println("La cabina ya está limpia y disponible.");
    }

    public void reportFailure(GamingBooth booth) {
        booth.setState(new MaintenanceState());
        System.out.println("Falla reportada. La cabina pasa a mantenimiento.");
    }

    public String getName() {
        return "Disponible";
    }
}

class ReservedState implements GamingBoothState {
    public void reserve(GamingBooth booth, String playerName) {
        System.out.println("La cabina ya está reservada para " + booth.getPlayerName() + ".");
    }

    public void startSession(GamingBooth booth, int minutes) {
        booth.setSessionMinutes(minutes);
        booth.setState(new InUseState());
        System.out.println("Sesión iniciada para " + booth.getPlayerName() + " por " + minutes + " minutos.");
    }

    public void finishSession(GamingBooth booth) {
        System.out.println("No se puede finalizar porque la sesión todavía no ha iniciado.");
    }

    public void clean(GamingBooth booth) {
        System.out.println("No se puede limpiar porque la cabina está reservada.");
    }

    public void reportFailure(GamingBooth booth) {
        booth.setState(new MaintenanceState());
        System.out.println("Falla detectada antes de iniciar. La cabina pasa a mantenimiento.");
    }

    public String getName() {
        return "Reservada";
    }
}

class InUseState implements GamingBoothState {
    public void reserve(GamingBooth booth, String playerName) {
        System.out.println("No se puede reservar porque la cabina está en uso.");
    }

    public void startSession(GamingBooth booth, int minutes) {
        System.out.println("La sesión ya se encuentra activa.");
    }

    public void finishSession(GamingBooth booth) {
        booth.setState(new CleaningState());
        System.out.println("Sesión finalizada. La cabina debe limpiarse antes de volver a estar disponible.");
    }

    public void clean(GamingBooth booth) {
        System.out.println("No se puede limpiar mientras el jugador está usando la cabina.");
    }

    public void reportFailure(GamingBooth booth) {
        booth.setState(new MaintenanceState());
        System.out.println("Falla durante la sesión. La cabina pasa a mantenimiento.");
    }

    public String getName() {
        return "En uso";
    }
}

class CleaningState implements GamingBoothState {
    public void reserve(GamingBooth booth, String playerName) {
        System.out.println("No se puede reservar porque la cabina está en limpieza.");
    }

    public void startSession(GamingBooth booth, int minutes) {
        System.out.println("No se puede iniciar sesión hasta terminar la limpieza.");
    }

    public void finishSession(GamingBooth booth) {
        System.out.println("La sesión ya fue finalizada.");
    }

    public void clean(GamingBooth booth) {
        booth.setPlayerName("Sin jugador asignado");
        booth.setSessionMinutes(0);
        booth.setState(new AvailableState());
        System.out.println("Limpieza completada. La cabina vuelve a estar disponible.");
    }

    public void reportFailure(GamingBooth booth) {
        booth.setState(new MaintenanceState());
        System.out.println("Falla encontrada durante limpieza. La cabina pasa a mantenimiento.");
    }

    public String getName() {
        return "En limpieza";
    }
}

class MaintenanceState implements GamingBoothState {
    public void reserve(GamingBooth booth, String playerName) {
        System.out.println("No se puede reservar porque la cabina está en mantenimiento.");
    }

    public void startSession(GamingBooth booth, int minutes) {
        System.out.println("No se puede iniciar sesión porque la cabina está fuera de servicio.");
    }

    public void finishSession(GamingBooth booth) {
        System.out.println("No hay sesión activa. La cabina está en mantenimiento.");
    }

    public void clean(GamingBooth booth) {
        booth.setPlayerName("Sin jugador asignado");
        booth.setSessionMinutes(0);
        booth.setState(new AvailableState());
        System.out.println("Mantenimiento finalizado. La cabina queda disponible nuevamente.");
    }

    public void reportFailure(GamingBooth booth) {
        System.out.println("La falla ya está registrada por soporte técnico.");
    }

    public String getName() {
        return "Mantenimiento";
    }
}

public class Main {
    public static void main(String[] args) {
        GamingBooth booth = new GamingBooth("VIP-01");

        System.out.println("Sistema inteligente de gestión de cabinas e-sports iniciado.");
        booth.showStatus();

        booth.reserve("Alejandro");
        booth.showStatus();

        booth.startSession(60);
        booth.showStatus();

        booth.finishSession();
        booth.showStatus();

        booth.clean();
        booth.showStatus();

        booth.reportFailure();
        booth.showStatus();

        booth.reserve("Laura");
        booth.showStatus();

        booth.clean();
        booth.showStatus();
    }
}
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Conditioner {

    private static final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public static final String FREEZE = "freeze";
    public static final String AUTO = "auto";
    public static final String FAN = "fan";

    public static void main(String[] args) {
        Conditioner conditioner = new Conditioner();
        int[] params = Arrays.stream(getLine().split("\s"))
                .mapToInt(Integer::parseInt)
                .toArray();
        String mode = getLine();
        byte tRoom = (byte) params[0];
        byte tCond = (byte) params[1];
        params = null;
        int tFinal = conditioner.operate(tRoom, tCond, mode);
        System.out.println(tFinal);
    }

    public byte operate(byte tRoom, byte tCond, String mode) {
        return switch (mode) {
            case FAN -> tRoom;
            case AUTO -> tCond;
            case FREEZE -> tRoom > tCond ? tCond : tRoom;
            default -> tRoom < tCond ? tCond : tRoom;
        };
    }

    public static String getLine() {
        String input = null;
        try {
            input = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return input;
    }
}

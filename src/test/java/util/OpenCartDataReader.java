package util;

import com.google.gson.JsonObject;

import java.io.IOException;
import java.util.Random;

public final class OpenCartDataReader {

    private static final String RUTA_JSON = "src/test/data/OpenCart/opencartUserData.json";
    private static final String ENV = System.getProperty("env", "qa");
    private static final Random RANDOM = new Random();

    private OpenCartDataReader() {
    }

    public static JsonObject getDataset(String datasetKey) throws IOException {
        return JsonDataProcessor.getObjectFromJson(RUTA_JSON, ENV, datasetKey);
    }

    /**
     * Genera email unico para registro: prefix + numero aleatorio + domain (ej. PruebaWalmart847291@gmail.com).
     */
    public static String generarEmailUnico(String datasetKey) throws IOException {
        JsonObject registro = getDataset(datasetKey);
        String prefix = registro.get("emailPrefix").getAsString();
        String domain = registro.get("emailDomain").getAsString();
        int numeroAleatorio = 100000 + RANDOM.nextInt(900000);
        return prefix + numeroAleatorio + domain;
    }
}

package ro.ase.ghisea.challenge09;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class JsonParser {

    public static String downloadText(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);
        Scanner scanner = new Scanner(conn.getInputStream()).useDelimiter("\\A");
        String result = scanner.hasNext() ? scanner.next() : "";
        conn.disconnect();
        return result;
    }

    public static List<Ceas> parsareJson(String jsonText) throws Exception {
        List<Ceas> lista = new ArrayList<>();
        JSONArray array = new JSONArray(jsonText);
        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);
            Ceas ceas = new Ceas();
            ceas.setMarca(obj.getString("marca"));
            ceas.setPret(obj.getInt("pret"));
            ceas.setRezistentLaApa(obj.getBoolean("rezistentLaApa"));
            ceas.setTip(obj.getString("tip"));
            lista.add(ceas);
        }
        return lista;
    }
}

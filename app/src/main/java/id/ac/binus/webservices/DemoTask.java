package id.ac.binus.webservices;

import android.content.Context;
import android.os.AsyncTask;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class DemoTask extends AsyncTask<Void, Void, String> {
    Context context;
    public DemoTask(Context context) {
        this.context = context;
    }

    public static String getData(){
        BufferedReader reader = null;
        String result = "";
        StringBuffer stringBuffer = new StringBuffer();
        try{
            URL url = new URL("https://itunes.apple.com/search?term=jack+johnson");
            HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
            //InputStream in = new BufferedInputStream(urlConnection.getInputStream());
            reader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));


            while ((result = reader.readLine()) !=null){
                stringBuffer.append(result);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return stringBuffer.toString();
    }

    @Override
    protected String doInBackground(Void... voids) {
        return getData();
    }

    @Override
    protected void onPostExecute(String s) {
        AlbumParser albumParser = new AlbumParser();
        try{
            albumParser.parseJSONToAlbum(this.context, new JSONObject(s));
        }catch (JSONException e){
            e.printStackTrace();
        }
    }
}

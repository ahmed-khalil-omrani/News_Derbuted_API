package org.sid;

import jakarta.websocket.DecodeException;
import jakarta.websocket.Decoder;
import jakarta.websocket.EndpointConfig;
import com.google.gson.Gson;
import com.google.gson.JsonArray;

public class JsonArrayDecoder implements Decoder.Text<JsonArray> {
    private static final Gson gson = new Gson();

    @Override
    public JsonArray decode(String s) throws DecodeException {
        try {
            return gson.fromJson(s, JsonArray.class);
        } catch (Exception e) {
            throw new DecodeException(s, "Unable to decode to JsonArray", e);
        }
    }

    @Override
    public boolean willDecode(String s) {
        // Basic check if input looks like a JSON array
        return s != null && s.trim().startsWith("[");
    }

    @Override
    public void init(EndpointConfig config) {
        // Optional: Initialization code
    }

    @Override
    public void destroy() {
        // Optional: Cleanup code
    }
}

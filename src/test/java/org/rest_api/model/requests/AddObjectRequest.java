package org.rest_api.model.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.rest_api.model.ObjectData;

// Root payload object corresponding to src/test/resources/payloads/objectRequestBody.json
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddObjectRequest {
    private String name = "Apple MacBook Pro 16";
    private ObjectData data;

    public ObjectData getData() {
        if (data == null) {
            data = new ObjectData();
        }
        return data;
    }
}

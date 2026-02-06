package org.natwest.model.responses;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.natwest.model.ObjectData;

/**
 * POJO mapping the example response in src/test/resources/payloads/objectResponseBody.json
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddObjectResponse {
    private String id;
    private String name;
    private ObjectData data;

    @JsonProperty("createdAt")
    private String createdAt;
}

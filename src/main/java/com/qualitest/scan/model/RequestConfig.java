package com.qualitest.scan.model;

import com.google.gson.annotations.SerializedName;
import lombok.*;

import java.util.List;

/**
 * 请求配置（对应 {@code request_config} 列）。
 *
 * @author qualitest
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestConfig {

    @SerializedName("method")
    private String method;

    @SerializedName("pathParams")
    private List<ApiParameter> pathParams;

    @SerializedName("queryParams")
    private List<ApiParameter> queryParams;

    @SerializedName("headerParams")
    private List<ApiParameter> headerParams;

    @SerializedName("cookieParams")
    private List<ApiParameter> cookieParams;

    @SerializedName("body")
    private RequestBody body;
}

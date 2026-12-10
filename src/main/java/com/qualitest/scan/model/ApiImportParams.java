package com.qualitest.scan.model;

import com.google.gson.annotations.SerializedName;
import lombok.*;

import java.util.List;

/**
 * IDEA 插件批量导入 API 的请求体根对象。
 * <p>
 * 包含目标项目 id 与 {@link ApiImportItem} 列表，序列化后 POST 到服务端导入接口。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiImportParams {

    @SerializedName("testProjectId")
    private Long testProjectId;

    /**
     * 上传类型：project / controllerAll / controllerSelect。
     * 服务端据此区分是否种子项目鉴权等策略。
     */
    @SerializedName("uploadType")
    private ApiImportUploadType uploadType;

    @SerializedName("apiList")
    private List<ApiImportItem> apiList;
}
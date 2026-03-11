package com.example.mobileNDL.model.response.admin;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
//@JsonInclude(JsonInclude.Include.NON_NULL)
public class CategoryAdminResponse {
    Long id;
    Long parentId;
    String name;
    List<CategoryAdminResponse> children;
    //List<Object> products;
    Boolean deleted;
}

package org.session03bai4.Model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Student {
    private String stuId;
    private String name;
    private double avgMark;
}

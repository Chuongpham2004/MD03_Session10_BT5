package org.example.md03_session10_bt5.wrapper;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Meta {
    private int currentPage;
    private int pageSize;
    private long totalElements;
    private int totalPages;
}

package kh.edu.istad.stockms.dto;

public record UserUpdateRequest (
        String name,
        String username,
        Boolean isActive
){
}

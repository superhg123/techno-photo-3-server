package com.zinnith.technophoto.presentation.request;

import lombok.Builder;
import lombok.ToString;

public record LoginRequest (String usuario, String contrasenia){
}

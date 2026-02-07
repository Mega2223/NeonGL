#version 330 core
layout(location = 0) in vec4 vertexPosition;
layout(location = 1) in vec4 vertexColor;

uniform float aspectRatio = 1;

out vec4 fragmentColor;

void main(){
    gl_Position.xyz = vertexPosition.xyz;
    gl_Position.y *= aspectRatio;
    gl_Position.w = 1;

    fragmentColor = vertexColor;
}
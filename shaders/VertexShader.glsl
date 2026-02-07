#version 330 core
layout(location = 0) in vec4 vertexPosition;

uniform float aspectRatio = 1;

void main(){
    gl_Position.xyz = vertexPosition.xyz;
    gl_Position.y *= aspectRatio;
    gl_Position.w = 1;
}
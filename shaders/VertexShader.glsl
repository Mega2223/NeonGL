#version 330 core
layout(location = 0) in vec4 vertexPosition;
layout(location = 1) in vec4 vertexColor;

out vec4 fragmentColor;

void main(){
    gl_Position.xyz = vertexPosition_modelspace.xyz;
    gl_Position.w = 1;

    fragmentColor = vertexColor;
}
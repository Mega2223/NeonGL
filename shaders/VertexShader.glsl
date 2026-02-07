#version 330 core
layout(location = 0) in vec4 vertexPosition;
layout(location = 1) in vec4 vertexColor;

uniform float aspectRatio = 1;
uniform float angle = 0;

out vec4 fragmentColor;

void main(){
    gl_Position.xyz = vec3(
        vertexPosition.x * cos(angle) + vertexPosition.y * sin(angle),
        vertexPosition.x * sin(angle) - vertexPosition.y * cos(angle),
        vertexPosition.z
    );
    gl_Position.y *= aspectRatio;
    gl_Position.w = 1;

    fragmentColor = vertexColor;
}
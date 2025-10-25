#version 330 core

layout(location = 0) in vec3 position;  // Position des Vertices
layout(location = 1) in vec2 texCoords; // Texturkoordinaten

out vec2 fragTexCoords; // Weitergabe der Texturkoordinaten an den Fragment Shader

uniform mat4 model;      // Model Matrix für Transformationen
uniform mat4 view;       // View Matrix
uniform mat4 projection; // Projektionsmatrix

void main() {
    // Transformation der Position durch Model, View und Projection Matrizen
    gl_Position = projection * view * model * vec4(position, 1.0);
    fragTexCoords = texCoords; // Weitergabe der Texturkoordinaten
}

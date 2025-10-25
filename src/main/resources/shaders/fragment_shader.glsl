#version 330 core

in vec2 fragTexCoords;   // Texturkoordinaten aus dem Vertex Shader

out vec4 FragColor;      // Ausgabefarbe des Fragments

uniform sampler2D textureSampler; // Der Textursampler

void main() {
    FragColor = texture(textureSampler, fragTexCoords); // Texturwert abholen
}

package GameEngine.shader;

import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;

public class ShaderProgram {

    private int programID;

    public ShaderProgram(String vertexShaderPath, String fragmentShaderPath) {
        String vertexSource = loadShaderSource(vertexShaderPath);
        String fragmentSource = loadShaderSource(fragmentShaderPath);
        int vertexShader = compileShader(GL20.GL_VERTEX_SHADER, vertexSource);
        int fragmentShader = compileShader(GL20.GL_FRAGMENT_SHADER, fragmentSource);

        programID = GL20.glCreateProgram();
        GL20.glAttachShader(programID, vertexShader);
        GL20.glAttachShader(programID, fragmentShader);
        GL20.glLinkProgram(programID);
        GL20.glValidateProgram(programID);

        if (GL20.glGetProgrami(programID, GL20.GL_LINK_STATUS) == GL11.GL_FALSE) {
            System.err.println("Shader-Programm konnte nicht verlinkt werden.");
            System.exit(-1);
        }

        GL20.glDeleteShader(vertexShader);
        GL20.glDeleteShader(fragmentShader);
    }

    private String loadShaderSource(String filePath) {
        StringBuilder shaderSource = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(getClass().getClassLoader().getResourceAsStream(filePath), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                shaderSource.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(-1);
        }
        return shaderSource.toString();
    }

    private int compileShader(int shaderType, String source) {
        int shaderID = GL20.glCreateShader(shaderType);
        GL20.glShaderSource(shaderID, source);
        GL20.glCompileShader(shaderID);

        if (GL20.glGetShaderi(shaderID, GL20.GL_COMPILE_STATUS) == GL11.GL_FALSE) {
            System.err.println("Shader Kompilierung fehlgeschlagen!");
            System.err.println(GL20.glGetShaderInfoLog(shaderID));
            System.exit(-1);
        }

        return shaderID;
    }

    public void use() {
        GL20.glUseProgram(programID);
    }

    public void cleanup() {
        GL20.glDeleteProgram(programID);
    }

    public int getProgramID() {
        return programID;
    }

    public void setUniformMat4(String name, Matrix4f matrix) {
        // Hole den Speicherort des Uniforms im Shader
        int location = GL20.glGetUniformLocation(programID, name);

        // Erstelle einen FloatBuffer, der genug Platz für 16 Floats hat (4x4 Matrix)
        FloatBuffer buffer = BufferUtils.createFloatBuffer(16);

        // Kopiere die Matrixwerte in den Buffer
        matrix.get(buffer);

        // Setze das Uniform im Shader mit der Matrix
        GL20.glUniformMatrix4fv(location, false, buffer);
    }


    public void setUniformInt(String name, int value) {
        int location = GL20.glGetUniformLocation(programID, name);
        GL20.glUniform1i(location, value);
    }
}

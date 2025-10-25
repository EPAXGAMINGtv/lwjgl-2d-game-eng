package GameEngine.RenderEngine;

import GameEngine.models.RawModel;
import GameEngine.shader.ShaderProgram;
import GameEngine.textures.Texture;
import org.joml.Matrix4f;
import org.lwjgl.opengl.*;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL13.glActiveTexture;

public class Renderer {

    private ShaderProgram shaderProgram;

    public Renderer() {
        shaderProgram = new ShaderProgram("shaders/vertex_shader.glsl", "shaders/fragment_shader.glsl");
    }

    public void prepare() {
        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
        glClearColor(0,1,0,1);
    }

    public void render(RawModel model, Texture texture, Matrix4f modelMatrix, Matrix4f viewMatrix, Matrix4f projectionMatrix) {
        shaderProgram.use();
        shaderProgram.setUniformMat4("model", modelMatrix);
        shaderProgram.setUniformMat4("view", viewMatrix);
        shaderProgram.setUniformMat4("projection", projectionMatrix);
        glActiveTexture(GL13.GL_TEXTURE0);
        glBindTexture(GL_TEXTURE_2D, texture.getTextureID());
        GL30.glBindVertexArray(model.getVaoID());
        glDrawElements(GL11.GL_TRIANGLES, model.getVertexCount(), GL11.GL_UNSIGNED_INT, 0);
        GL30.glBindVertexArray(0);
    }


    public void cleanup() {
        shaderProgram.cleanup();
    }
}

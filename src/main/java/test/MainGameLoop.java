package test;

import GameEngine.RenderEngine.Loader;
import GameEngine.RenderEngine.Renderer;
import GameEngine.RenderEngine.WindowManager;
import GameEngine.models.RawModel;
import GameEngine.textures.Texture;
import org.joml.Math;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL;

import java.awt.*;

public class MainGameLoop {

    public static void main(String[] args){
        float[] vertices = {
                -0.5f,  0.5f, 0.0f,  0.0f, 1.0f,
                -0.5f, -0.5f, 0.0f,  0.0f, 0.0f,
                0.5f, -0.5f, 0.0f,  1.0f, 0.0f,
                0.5f,  0.5f, 0.0f,  1.0f, 1.0f
        };
        int[] indices = {
                0, 1, 2,
                0, 2, 3

        };


        WindowManager.createWindow("test",new Dimension(1920,1080),true,false);
        GL.createCapabilities();
        Loader loader = new Loader();
        Texture shrek = loader.loadTexture("shrek.png");
        RawModel model = loader.loadVAO(vertices,indices);
        Renderer renderer = new Renderer();
        Matrix4f modelMatrix = new Matrix4f().identity();
        Matrix4f viewMatrix = new Matrix4f().lookAt(0,0,-3,0,0,0,0,1,0);
        Matrix4f pojectionMatrix =new Matrix4f().perspective((float) Math.toRadians(70),800f/600f,0.1f,100f);
        while (!WindowManager.get_should_close()){
            renderer.prepare();
            renderer.render(model,shrek,modelMatrix,viewMatrix,pojectionMatrix);
            WindowManager.update(true);

        }
        WindowManager.closeWindow();
    }

}

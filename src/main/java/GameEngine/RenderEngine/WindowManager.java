package GameEngine.RenderEngine;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.opengl.GL;

import java.awt.*;

import static org.lwjgl.glfw.GLFW.glfwInit;

public class WindowManager {

    public static long window;

    private static double lastTime = 0;
    private static int frames = 0;
    private static double fps = 0;

    private static double deltaTime = 0;

    public static void createWindow(String title, Dimension size,boolean isFullscreen,boolean useVsync){
        //glfw init
        if(!glfwInit()){
            System.out.println("can't init GLFW");
            System.exit(-1);
        }

        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MAJOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MINOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_FORWARD_COMPAT, GLFW.GLFW_TRUE);

        long monitor = isFullscreen ? GLFW.glfwGetPrimaryMonitor() : 0;
        GLFWVidMode vidMode = GLFW.glfwGetVideoMode(monitor);

        if (isFullscreen && vidMode != null) {
            size.width = vidMode.width();
            size.height = vidMode.height();
        }

        window = GLFW.glfwCreateWindow(size.width, size.height, title, monitor, 0);
        if (window == 0) {
            System.out.println("Failed to create the GLFW window!");
            System.exit(-1);
        }

        GLFW.glfwMakeContextCurrent(window);

        if (useVsync) {
            GLFW.glfwSwapInterval(1);
        } else {
            GLFW.glfwSwapInterval(0);
        }

        GLFW.glfwShowWindow(window);
    }

    public static void createWindow(String title, int width,int height,boolean isFullscreen,boolean useVsync){
        if(!glfwInit()){
            System.out.println("can't init GLFW");
            System.exit(-1);
        }

        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MAJOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MINOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_FORWARD_COMPAT, GLFW.GLFW_TRUE);

        long monitor = isFullscreen ? GLFW.glfwGetPrimaryMonitor() : 0;
        GLFWVidMode vidMode = GLFW.glfwGetVideoMode(monitor);

        if (isFullscreen && vidMode != null) {
            width = vidMode.width();
            height = vidMode.height();
        }

         window = GLFW.glfwCreateWindow(width, height, title, monitor, 0);
        if (window == 0) {
            System.out.println("Failed to create the GLFW window!");
            System.exit(-1);
        }

        GLFW.glfwMakeContextCurrent(window);

        if (useVsync) {
            GLFW.glfwSwapInterval(1);
        } else {
            GLFW.glfwSwapInterval(0);
        }

        GLFW.glfwShowWindow(window);

        GL.createCapabilities();
    }

    public static void update(boolean debugFPS){
        double currentTime = GLFW.glfwGetTime();
        deltaTime = currentTime - lastTime;
        lastTime = currentTime;
        frames++;
        if (debugFPS && currentTime - lastTime >= 1.0) {
            fps = frames;
            System.out.println("FPS: " + fps);
            frames = 0;
            lastTime = currentTime;
        }
        GLFW.glfwSwapBuffers(window);
        GLFW.glfwPollEvents();
    }

    public static void update(){
            double currentTime = GLFW.glfwGetTime();
            deltaTime = currentTime - lastTime;
            lastTime = currentTime;
            GLFW.glfwSwapBuffers(window);
            GLFW.glfwPollEvents();
    }

    public static void closeWindow(){
        GLFW.glfwDestroyWindow(window);
        GLFW.glfwTerminate();
    }

    public static double getDeltaTime() {
        return deltaTime;
    }

    public static boolean get_should_close(){
        return GLFW.glfwWindowShouldClose(window);
    }
}

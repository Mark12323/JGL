package org.example;

import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.NULL;

public class Main {

    private long window;

    public void run() {
        init();
        loop();

        glfwDestroyWindow(window);

        // Terminate GLFW
        glfwTerminate();

        // Free the error callback
        GLFWErrorCallback callback = glfwSetErrorCallback(null);
        if (callback != null) {
            callback.free();
        }
    }

    private void init() {
        // Print GLFW errors to System.err
        GLFWErrorCallback.createPrint(System.err).set();
        glfwInitHint(GLFW_PLATFORM, GLFW_PLATFORM_X11);
        // Initialize GLFW
        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        // Configure the window
        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);

        window = glfwCreateWindow(
                800,
                600,
                "My First LWJGL OpenGL Window",
                NULL,
                NULL
        );

        if (window == NULL) {
            throw new RuntimeException("Failed to create GLFW window");
        }
        glfwSetKeyCallback(window, (windowHandle, key, scancode, action, mods) -> {
            if (key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE) {
                glfwSetWindowShouldClose(windowHandle, true);
            }
        });

        // Make the OpenGL context current
        glfwMakeContextCurrent(window);

        // Enable V-Sync
        glfwSwapInterval(1);

        // Show the window
        glfwShowWindow(window);

        // Initialize OpenGL bindings
        GL.createCapabilities();
    }

    private void loop() {

        while (!glfwWindowShouldClose(window)) {

            // Set background color
            glClearColor(
                    0.2f,   // Red
                    0.4f,   // Green
                    0.8f,   // Blue
                    1.0f    // Alpha
            );

            // Clear the framebuffer
            glClear(GL_COLOR_BUFFER_BIT);

            // Swap front/back buffers
            glfwSwapBuffers(window);

            // Process events
            glfwPollEvents();
        }
    }

    public static void main(String[] args) {
        new Main().run();
    }
}
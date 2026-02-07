package objects;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL43;
import org.lwjgl.system.MemoryUtil;

import static org.lwjgl.glfw.GLFW.glfwInit;

public class Window {
    public final long windowName; // ID da janela no GLFW
    public int width;
    public int height;
    final String title;

    public Window(String title, int width, int height) {
        this.width = width;
        this.height = height;
        this.title = title;

        if ( !glfwInit() ) {throw new IllegalStateException("Unable to initialize GLFW");}

        windowName = GLFW.glfwCreateWindow(width,height,title, MemoryUtil.NULL,MemoryUtil.NULL);
    }

    public void update(){
        if(GLFW.glfwWindowShouldClose(windowName)){
            GLFW.glfwDestroyWindow(windowName);
            System.exit(0);
        }
        fitViewport();
        GLFW.glfwSwapBuffers(windowName); // Troca o buffer de renderização e o de display
        GLFW.glfwPollEvents();
        clear(); // Limpa o buffer de renderização
    }

    void clear(){
        GL30.glClear(GL30.GL_COLOR_BUFFER_BIT | GL30.GL_DEPTH_BUFFER_BIT);
    }

    public void init(){
        GLFWErrorCallback.createPrint(System.err).set();
        // Erros do GLFW serão passados para a stream de erro padrão

        // Propriedades da janela:
        GLFW.glfwDefaultWindowHints();
        GLFW.glfwMakeContextCurrent(windowName);
        GLFW.glfwWindowHint(GLFW.GLFW_RESIZABLE,GLFW.GLFW_TRUE);
        GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_PROFILE,GLFW.GLFW_OPENGL_CORE_PROFILE);
        GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_FORWARD_COMPAT, GL30.GL_TRUE);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MAJOR,3);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MINOR,2);
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GLFW.GLFW_TRUE);

        GL.createCapabilities(); // Inicializa o OpenGL e seta propriedades
        GL43.glEnable(GL43.GL_DEBUG_OUTPUT);
        GL43.glEnable(GL43.GL_DEBUG_OUTPUT_SYNCHRONOUS);
        GL30.glEnable(GL30.GL_DEPTH_TEST);
        GL30.glEnable(GL30.GL_BLEND);
        GL30.glDisable(GL30.GL_CULL_FACE);
        GL30.glDepthFunc(GL30.GL_LESS);
        GL30.glBlendFunc(GL30.GL_SRC_ALPHA, GL30.GL_ONE_MINUS_SRC_ALPHA);

        GLFW.glfwShowWindow(windowName);

        GLFW.glfwSetWindowSizeCallback(windowName, (l, w, h) -> {
            width = w; height = h; // Evento de redimensionação
            GL30.glViewport(0,0,width,height);
        });
    }

    public void setClearColor(float r, float g, float b, float a){
        GL30.glClearColor(r,g,b,a);
    }

    public void fitViewport(){
        GL30.glViewport(0,0,width,height);
    }
}

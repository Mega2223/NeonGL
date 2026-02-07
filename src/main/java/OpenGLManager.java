import org.lwjgl.opengl.GL30;

import java.io.File;

public class OpenGLManager {
    private OpenGLManager(){};

    // Manda uma cópia da array para a GPU e retorna o nome simbólico do array
    public static int genArrayBufferObject(float[] data) {
        int vbo = GL30.glGenBuffers();
        GL30.glBindBuffer(GL30.GL_ARRAY_BUFFER, vbo);
        GL30.glBufferData(GL30.GL_ARRAY_BUFFER, data, GL30.GL_STATIC_DRAW);
        return vbo;
    }

    static final String sep = File.separator; // É diferente no Linux e no Windows

    public static int compileShader(){
        String vertexShader = Utils.readFile(Utils.src+"\\shaders\\VertexShader.glsl".replace("\\",sep));
        String fragmentShader = Utils.readFile(Utils.src+"\\shaders\\FragmentShader.glsl".replace("\\",sep));

        return 0;
    }
}

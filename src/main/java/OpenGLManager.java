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

    public static int compileShaderProgram(){
        String vertexShader = Utils.readFile(Utils.src+"\\shaders\\VertexShader.glsl".replace("\\",sep));
        String fragmentShader = Utils.readFile(Utils.src+"\\shaders\\FragmentShader.glsl".replace("\\",sep));

        int shaderProgram = GL30.glCreateProgram();

        int vertexShaderC = compileShader(GL30.GL_VERTEX_SHADER,vertexShader);
        int fragmentShaderC = compileShader(GL30.GL_FRAGMENT_SHADER,fragmentShader);

        if(GL30.glGetError() != 0) {System.exit(5);}

        GL30.glAttachShader(shaderProgram,vertexShaderC);
        GL30.glAttachShader(shaderProgram,fragmentShaderC);

        if(GL30.glGetError() != 0) {System.exit(6);}

        GL30.glLinkProgram(shaderProgram);

        if(GL30.glGetError() != 0) {System.exit(7);}


        return shaderProgram;
    }

    private static int compileShader(int shaderType, String shaderContent){
        int shader = GL30.glCreateShader(shaderType);
        GL30.glShaderSource(shader,shaderContent);
        GL30.glCompileShader(shader);
        if(GL30.glGetShaderi(shader,GL30.GL_COMPILE_STATUS) == GL30.GL_FALSE){
            System.err.println("Failed to compile shader " + shader);
            System.err.println("\nContents:\n" + shaderContent);
            System.err.println("\nError:\n");
            System.err.println(GL30.glGetShaderInfoLog(shader));
            System.exit(-1);
        }
        return shader;
    }
}

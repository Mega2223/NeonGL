import objects.Window;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL30;

public class Main {

    static int frame = 0;

    public static void main(String[] args) {

        Window window = new Window("Janela",128,128);
        window.init(); // Cria as capacidades do OpenGL
        // (qualquer chamada do OpenGL) feita antes daqui daria um erro pois não há
        // contexto OpenGL

        // declaramos nosso triângulo
        float[] triangle = {
                .5F,0,0,0,
                -.5F,0,0,0,
                0, (float) Math.sqrt(.5F),0,0
        };
        int triangleArray = OpenGLManager.genArrayBufferObject(triangle);
        // manda o array de informação para a GPU

        float[] colors = {
                1,0,0,1, // vermelho
                0,1,0,1, // verde
                0,0,1,1  // azul
        };
        int colorArray = OpenGLManager.genArrayBufferObject(colors);

        // Compila o shader
        int shaderProgram = OpenGLManager.compileShaderProgram();


        // Loop de renderização
        long milisSinceLastRender = 0;
        long lastRenderEpochMilis = System.currentTimeMillis();

        while (!GLFW.glfwWindowShouldClose(window.windowName)) {
            milisSinceLastRender += System.currentTimeMillis() - lastRenderEpochMilis;
            lastRenderEpochMilis = System.currentTimeMillis();

            if (milisSinceLastRender > (1000 / Utils.TARGET_FPS)) {
                // Caso já tenha se passado tempo suficiente, renderiza a cena
                long cycleStart = System.currentTimeMillis();
                aspectRatio = window.width / (float) window.height;
                renderTriangle(shaderProgram,triangleArray,colorArray);
                window.update();
                milisSinceLastRender = 0;
                frame++;
            }
        }
    }

    static float aspectRatio = 1;

    static final int VERTEX_LOC = 0; // localização do ponto que definimos no shader
    static final int COLOR_LOC = 1; // localização da cor

    public static void renderTriangle(int shaderProgram, int vertexArray, int colorArray){
        int error = GL30.glGetError();
        if(error != 0){
            System.out.printf("ERROR: %d (frame %d)\n",error,frame);
        }

        GL30.glUseProgram(shaderProgram); // Falamos pro OpenGL usar o nosso shader

        int aspectRatioLoc = GL30.glGetUniformLocation(shaderProgram,"aspectRatio");
        // pega o ID do uniform do aspectRatio pelo nome
        int angleLoc = GL30.glGetUniformLocation(shaderProgram,"angle");
        // pega o ID do uniform do aspectRatio pelo nome

        GL30.glUniform1f(aspectRatioLoc,aspectRatio);
        GL30.glUniform1f(angleLoc,frame/60F);

        GL30.glBindBuffer(GL30.GL_ARRAY_BUFFER, vertexArray); // Coloca o buffer de vértices na localização simbólica GL_ARRAY_BUFFER
        GL30.glEnableVertexAttribArray(VERTEX_LOC); // Define o nosso buffer como uma "array de atributos"
        GL30.glEnableVertexAttribArray(COLOR_LOC);

        // Explica os dados do array de vertices (3 pontos, em formato de float)
        GL30.glVertexAttribPointer(VERTEX_LOC, 4, GL30.GL_FLOAT, false, 0, 0L);
        GL30.glBindBuffer(GL30.GL_ARRAY_BUFFER, colorArray);
        GL30.glVertexAttribPointer(COLOR_LOC, 4, GL30.GL_FLOAT, false, 0, 0L);

        GL30.glDrawArrays(GL30.GL_TRIANGLES, 0, 3);
        GL30.glDisableVertexAttribArray(VERTEX_LOC);
        GL30.glDisableVertexAttribArray(COLOR_LOC);
    }
}

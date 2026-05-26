package escena3d;

import com.jogamp.opengl.GL2;
import java.util.Random;
import com.jogamp.opengl.util.texture.Texture;
import com.jogamp.opengl.util.texture.TextureIO;
import java.io.IOException;
/**
 *
 * @author ygarc
 */
public class Mundo {


    private final Random random =
            new Random(10);
    
    //Texturas de pasto------------------------------------------------------------
    private Texture texturaPasto; //Pasto
    private Texture texturaTronco;//Tronco
    private Texture texturaHojas; //Hojas
    private Texture texturaSol;   //Sol

    private boolean texturaCargada = false;
    
  //----------------------------------------
    

    // posiciones fijas
    private final float[] arbolX =
            new float[40];

    private final float[] arbolZ =
            new float[40];

    private final float[] arbolEscala =
            new float[40];

    public Mundo() {

        // generar una sola vez
        for (int i = 0; i < 40; i++) {

            arbolX[i] =
                    random.nextFloat() * 80f - 40f;

            arbolZ[i] =
                    random.nextFloat() * 80f - 40f;

            arbolEscala[i] =
                    0.8f +
                    random.nextFloat() * 1.4f;
        }
    }
    
    private void cargarTexturas(GL2 gl) {

    if (texturaCargada) {
        return;
    }

    try {

        
//-------------------Textura del pasto ------------------------        
        texturaPasto =
                TextureIO.newTexture(
                        getClass().getResource(
                                "pasto.jpg"
                        ),
                        true,
                        "jpg"
                );
        
//----------------------------------------------------------------------------------------        
//-------------------Textura del tronco------------------------        
        texturaTronco =
        TextureIO.newTexture(
                getClass().getResource(
                        "tronco.jpg"
                ),
                true,
                "jpg"
        );
//------------------------------------------------------------------------------        
 
 //-------------------Textura de hojas------------------------
        texturaHojas =
        TextureIO.newTexture(
                getClass().getResource(
                        "hojas.jpg"
                ),
                true,
                "jpg"
        );
//-----------------------------------------------------------------
        
//-------------------Textura sol --------------------------------
        texturaSol =
        TextureIO.newTexture(
                getClass().getResource(
                        "sol.png"
                ),
                true,
                "png"
        );
//---------------------------------------------------------------------------
        texturaPasto.enable(gl);

        texturaCargada = true;

        System.out.println(
                "Textura cargada correctamente"
        );

    } catch (IOException e) {

        System.out.println(
                "Error cargando textura"
        );

        e.printStackTrace();
    }
}

    public void dibujar(GL2 gl) {

        cargarTexturas(gl);

        dibujarPiso(gl);
         dibujarSol(gl);

        dibujarPiso(gl);
        dibujarSol(gl);

        // usar posiciones ya generadas
        for (int i = 0; i < 40; i++) {

            dibujarArbol(
                    gl,
                    arbolX[i],
                    0,
                    arbolZ[i],
                    arbolEscala[i]
            );
        }
    }

    // ==================================================
    // PISO
    // ==================================================
private void dibujarPiso(GL2 gl) {

    gl.glEnable(GL2.GL_TEXTURE_2D);

    if (texturaPasto != null) {
        texturaPasto.bind(gl);
    }

    gl.glDisable(GL2.GL_LIGHTING);

    gl.glColor3f(1f,1f,1f);

    gl.glBegin(GL2.GL_QUADS);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(-100f,0f,-100f);

    gl.glTexCoord2f(25,0);
    gl.glVertex3f(100f,0f,-100f);

    gl.glTexCoord2f(25,25);
    gl.glVertex3f(100f,0f,100f);

    gl.glTexCoord2f(0,25);
    gl.glVertex3f(-100f,0f,100f);

    gl.glEnd();

    gl.glDisable(GL2.GL_TEXTURE_2D);

    gl.glEnable(GL2.GL_LIGHTING);
}

    // ==================================================
    // SOL
    // ==================================================
//private void dibujarSol(GL2 gl) {
//
//    gl.glDisable(GL2.GL_LIGHTING);
//
//    gl.glEnable(GL2.GL_TEXTURE_2D);
//
//    if (texturaSol != null) {
//        texturaSol.bind(gl);
//    }
//
//    gl.glPushMatrix();
//
//    gl.glTranslatef(
//            0f,
//            30f,
//            -45f
//    );
//
//    gl.glColor3f(1f,1f,1f);
//
//    float radio = 6f;
//
//    gl.glBegin(GL2.GL_QUADS);
//
//    gl.glTexCoord2f(0,0);
//    gl.glVertex3f(-radio,-radio,0);
//
//    gl.glTexCoord2f(1,0);
//    gl.glVertex3f(radio,-radio,0);
//
//    gl.glTexCoord2f(1,1);
//    gl.glVertex3f(radio,radio,0);
//
//    gl.glTexCoord2f(0,1);
//    gl.glVertex3f(-radio,radio,0);
//
//    gl.glEnd();
//
//    gl.glPopMatrix();
//
//    gl.glDisable(GL2.GL_TEXTURE_2D);
//
//    gl.glEnable(GL2.GL_LIGHTING);
//}

private void dibujarSol(GL2 gl) {

    gl.glDisable(GL2.GL_LIGHTING);

    gl.glEnable(GL2.GL_TEXTURE_2D);

    // activar transparencia
    gl.glEnable(GL2.GL_BLEND);

    gl.glBlendFunc(
            GL2.GL_SRC_ALPHA,
            GL2.GL_ONE_MINUS_SRC_ALPHA
    );

    if (texturaSol != null) {
        texturaSol.bind(gl);
    }

    gl.glPushMatrix();

    gl.glTranslatef(
            0f,
            30f,
            -45f
    );

    gl.glColor3f(1f,1f,1f);

    float radio = 6f;

    gl.glBegin(GL2.GL_QUADS);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(-radio,-radio,0);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(radio,-radio,0);

    gl.glTexCoord2f(1,1);
    gl.glVertex3f(radio,radio,0);

    gl.glTexCoord2f(0,1);
    gl.glVertex3f(-radio,radio,0);

    gl.glEnd();

    gl.glPopMatrix();

    gl.glDisable(GL2.GL_BLEND);
    gl.glDisable(GL2.GL_TEXTURE_2D);

    gl.glEnable(GL2.GL_LIGHTING);
}

    // ==================================================
    // ARBOL
    // ==================================================
    private void dibujarArbol(
            GL2 gl,
            float x,
            float y,
            float z,
            float escala
    ) {

        gl.glPushMatrix();

        gl.glTranslatef(x,y,z);

        gl.glScalef(
                escala,
                escala,
                escala
        );

        dibujarSombra(gl);

        
// tronco texturizado

            gl.glEnable(GL2.GL_TEXTURE_2D);

            if (texturaTronco != null) {
            texturaTronco.bind(gl);
            }

            gl.glColor3f(1f,1f,1f);

            gl.glPushMatrix();

            gl.glTranslatef(0,2,0);

            gl.glScalef(
            0.7f,
            4f,
            0.7f
            );

        dibujarCuboTexturizado(gl);

        gl.glPopMatrix();

        gl.glDisable(GL2.GL_TEXTURE_2D);



            gl.glEnable(GL2.GL_TEXTURE_2D);

            if (texturaHojas != null) {
            texturaHojas.bind(gl);
            }

            gl.glColor3f(1f,1f,1f);

            // copa 1
            gl.glPushMatrix();

            gl.glTranslatef(0,5,0);

            gl.glScalef(
            3f,
            3f,
            3f
            );

            dibujarPiramideTexturizada(gl);

            gl.glPopMatrix();

            // copa 2
            gl.glPushMatrix();

            gl.glTranslatef(0,7,0);

            gl.glScalef(
            2.3f,
            2.3f,
            2.3f
            );

            dibujarPiramideTexturizada(gl);

            gl.glPopMatrix();

            gl.glDisable(GL2.GL_TEXTURE_2D);

            gl.glPopMatrix();
    }

    // ==================================================
    // SOMBRA
    // ==================================================
private void dibujarSombra(GL2 gl) {

    gl.glDisable(GL2.GL_LIGHTING);

    gl.glPushMatrix();

    // apenas arriba del piso
    gl.glTranslatef(
            0f,
            0.01f,
            0f
    );

    // forma ovalada
    gl.glScalef(
            2.6f,
            1f,
            2.0f
    );

    gl.glBegin(GL2.GL_TRIANGLE_FAN);

    // centro oscuro
    gl.glColor4f(
            0f,
            0f,
            0f,
            0.18f
    );

    gl.glVertex3f(
            0f,
            0f,
            0f
    );

    // borde transparente
    for (int i = 0; i <= 60; i++) {

        double angulo =
                2 * Math.PI * i / 60;

        gl.glColor4f(
                0f,
                0f,
                0f,
                0.01f
        );

        gl.glVertex3d(
                Math.cos(angulo),
                0,
                Math.sin(angulo)
        );
    }

    gl.glEnd();

    gl.glPopMatrix();

    gl.glEnable(GL2.GL_LIGHTING);
}
    // ==================================================
    // CUBO
    // ==================================================
    private void dibujarCubo(GL2 gl) {

        gl.glBegin(GL2.GL_QUADS);

        gl.glNormal3f(0,0,1);
        gl.glVertex3f(-1,-1,1);
        gl.glVertex3f(1,-1,1);
        gl.glVertex3f(1,1,1);
        gl.glVertex3f(-1,1,1);

        gl.glNormal3f(0,0,-1);
        gl.glVertex3f(-1,-1,-1);
        gl.glVertex3f(1,-1,-1);
        gl.glVertex3f(1,1,-1);
        gl.glVertex3f(-1,1,-1);

        gl.glNormal3f(1,0,0);
        gl.glVertex3f(1,-1,-1);
        gl.glVertex3f(1,-1,1);
        gl.glVertex3f(1,1,1);
        gl.glVertex3f(1,1,-1);

        gl.glNormal3f(-1,0,0);
        gl.glVertex3f(-1,-1,-1);
        gl.glVertex3f(-1,-1,1);
        gl.glVertex3f(-1,1,1);
        gl.glVertex3f(-1,1,-1);

        gl.glNormal3f(0,1,0);
        gl.glVertex3f(-1,1,-1);
        gl.glVertex3f(1,1,-1);
        gl.glVertex3f(1,1,1);
        gl.glVertex3f(-1,1,1);

        gl.glNormal3f(0,-1,0);
        gl.glVertex3f(-1,-1,-1);
        gl.glVertex3f(1,-1,-1);
        gl.glVertex3f(1,-1,1);
        gl.glVertex3f(-1,-1,1);

        gl.glEnd();
    }
    
    
    private void dibujarCuboTexturizado(GL2 gl) {

    gl.glBegin(GL2.GL_QUADS);

    // frente
    gl.glNormal3f(0,0,1);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(-1,-1,1);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(1,-1,1);

    gl.glTexCoord2f(1,1);
    gl.glVertex3f(1,1,1);

    gl.glTexCoord2f(0,1);
    gl.glVertex3f(-1,1,1);

    // atrás
    gl.glNormal3f(0,0,-1);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(-1,-1,-1);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(1,-1,-1);

    gl.glTexCoord2f(1,1);
    gl.glVertex3f(1,1,-1);

    gl.glTexCoord2f(0,1);
    gl.glVertex3f(-1,1,-1);

    // derecha
    gl.glNormal3f(1,0,0);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(1,-1,-1);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(1,-1,1);

    gl.glTexCoord2f(1,1);
    gl.glVertex3f(1,1,1);

    gl.glTexCoord2f(0,1);
    gl.glVertex3f(1,1,-1);

    // izquierda
    gl.glNormal3f(-1,0,0);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(-1,-1,-1);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(-1,-1,1);

    gl.glTexCoord2f(1,1);
    gl.glVertex3f(-1,1,1);

    gl.glTexCoord2f(0,1);
    gl.glVertex3f(-1,1,-1);

    // arriba
    gl.glNormal3f(0,1,0);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(-1,1,-1);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(1,1,-1);

    gl.glTexCoord2f(1,1);
    gl.glVertex3f(1,1,1);

    gl.glTexCoord2f(0,1);
    gl.glVertex3f(-1,1,1);

    // abajo
    gl.glNormal3f(0,-1,0);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(-1,-1,-1);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(1,-1,-1);

    gl.glTexCoord2f(1,1);
    gl.glVertex3f(1,-1,1);

    gl.glTexCoord2f(0,1);
    gl.glVertex3f(-1,-1,1);

    gl.glEnd();
}

    // ==================================================
    // PIRAMIDE
    // ==================================================
    private void dibujarPiramide(GL2 gl) {

        gl.glBegin(GL2.GL_TRIANGLES);

        gl.glNormal3f(0,1,1);
        gl.glVertex3f(0,1,0);
        gl.glVertex3f(-1,-1,1);
        gl.glVertex3f(1,-1,1);

        gl.glNormal3f(1,1,0);
        gl.glVertex3f(0,1,0);
        gl.glVertex3f(1,-1,1);
        gl.glVertex3f(1,-1,-1);

        gl.glNormal3f(0,1,-1);
        gl.glVertex3f(0,1,0);
        gl.glVertex3f(1,-1,-1);
        gl.glVertex3f(-1,-1,-1);

        gl.glNormal3f(-1,1,0);
        gl.glVertex3f(0,1,0);
        gl.glVertex3f(-1,-1,-1);
        gl.glVertex3f(-1,-1,1);

        gl.glEnd();
    }
    
    private void dibujarPiramideTexturizada(GL2 gl) {

    gl.glBegin(GL2.GL_TRIANGLES);

    // frente
    gl.glNormal3f(0,1,1);

    gl.glTexCoord2f(0.5f,1f);
    gl.glVertex3f(0,1,0);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(-1,-1,1);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(1,-1,1);

    // derecha
    gl.glNormal3f(1,1,0);

    gl.glTexCoord2f(0.5f,1f);
    gl.glVertex3f(0,1,0);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(1,-1,1);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(1,-1,-1);

    // atrás
    gl.glNormal3f(0,1,-1);

    gl.glTexCoord2f(0.5f,1f);
    gl.glVertex3f(0,1,0);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(1,-1,-1);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(-1,-1,-1);

    // izquierda
    gl.glNormal3f(-1,1,0);

    gl.glTexCoord2f(0.5f,1f);
    gl.glVertex3f(0,1,0);

    gl.glTexCoord2f(0,0);
    gl.glVertex3f(-1,-1,-1);

    gl.glTexCoord2f(1,0);
    gl.glVertex3f(-1,-1,1);

    gl.glEnd();
}
}

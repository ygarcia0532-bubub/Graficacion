
package escena3d;

import com.jogamp.opengl.GL;
import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.GLCapabilities;
import com.jogamp.opengl.GLEventListener;
import com.jogamp.opengl.GLProfile;
import com.jogamp.opengl.awt.GLJPanel;
import com.jogamp.opengl.fixedfunc.GLMatrixFunc;
import com.jogamp.opengl.glu.GLU;
import com.jogamp.opengl.util.Animator;

import javax.swing.JFrame;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

/**
 *
 * @author ygarc
 */
public class MainEscena implements
        GLEventListener,
        MouseListener,
        MouseMotionListener,
        MouseWheelListener {

    private final GLU glu =
            new GLU();

    private final Camara camara =
            new Camara();

    private final Mundo mundo =
            new Mundo();

    public static void main(String[] args) {

        GLProfile.initSingleton();

        GLProfile profile =
                GLProfile.getMaxFixedFunc(true);

        GLCapabilities capabilities =
                new GLCapabilities(profile);

        GLJPanel panel =
                new GLJPanel(capabilities);

        MainEscena escena =
                new MainEscena();

        panel.addGLEventListener(escena);

        panel.addMouseListener(escena);
        panel.addMouseMotionListener(escena);
        panel.addMouseWheelListener(escena);

        JFrame frame =
                new JFrame("Escena 3D");

        frame.setSize(1000, 700);

        frame.add(panel);

        frame.setLocationRelativeTo(null);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        frame.setVisible(true);

        Animator animator =
                new Animator(panel);

        animator.start();
    }

    @Override
    public void init(GLAutoDrawable drawable) {

        GL2 gl =
                drawable.getGL().getGL2();

        // cielo
        gl.glClearColor(
                0.5f,
                0.8f,
                1f,
                1f
        );

        gl.glEnable(GL.GL_DEPTH_TEST);

        // iluminación
        gl.glEnable(GL2.GL_LIGHTING);
        gl.glEnable(GL2.GL_LIGHT0);

        float[] lightPos =
                {0f, 35f, -25f, 1f};

        float[] diffuse =
                {1f, 1f, 0.9f, 1f};

        float[] ambient =
                {0.35f, 0.35f, 0.35f, 1f};
        
        float[] specular =
        {1f, 1f, 1f, 1f};

        gl.glLightfv(
                GL2.GL_LIGHT0,
                GL2.GL_POSITION,
                lightPos,
                0
        );

        gl.glLightfv(
                GL2.GL_LIGHT0,
                GL2.GL_DIFFUSE,
                diffuse,
                0
        );
        gl.glLightfv(
                GL2.GL_LIGHT0,
                GL2.GL_SPECULAR,
                specular,
                0
        );

        gl.glLightfv(
                GL2.GL_LIGHT0,
                GL2.GL_AMBIENT,
                ambient,
                0
        );

        gl.glEnable(GL2.GL_NORMALIZE);
        
        float[] materialDiffuse =
        {0.9f, 0.9f, 0.9f, 1f};

        float[] materialSpecular =
        {0.6f, 0.6f, 0.6f, 1f};

        gl.glMaterialfv(
        GL2.GL_FRONT,
        GL2.GL_DIFFUSE,
        materialDiffuse,
        0
        );

        gl.glMaterialfv(
        GL2.GL_FRONT,
        GL2.GL_SPECULAR,
        materialSpecular,
        0
        );

        gl.glMaterialf(
        GL2.GL_FRONT,
        GL2.GL_SHININESS,
        35f
        );
    }

    @Override
    public void display(GLAutoDrawable drawable) {

        GL2 gl =
                drawable.getGL().getGL2();

        gl.glClear(
                GL.GL_COLOR_BUFFER_BIT
                        | GL.GL_DEPTH_BUFFER_BIT
        );

        gl.glMatrixMode(
                GLMatrixFunc.GL_MODELVIEW
        );

        gl.glLoadIdentity();

        // ==================================================
        // CAMARA ORBITAL ESTABLE
        // ==================================================

        double yaw =
                Math.toRadians(
                        camara.yaw
                );

        double pitch =
                Math.toRadians(
                        camara.pitch
                );

        double eyeX =
                camara.zoom *
                        Math.cos(pitch) *
                        Math.sin(yaw);

        double eyeY =
                camara.zoom *
                        Math.sin(pitch);

        double eyeZ =
                camara.zoom *
                        Math.cos(pitch) *
                        Math.cos(yaw);

        glu.gluLookAt(
                eyeX,
                eyeY,
                eyeZ,

                0,
                4,
                0,

                0,
                1,
                0
        );

        mundo.dibujar(gl);
    }

    @Override
    public void reshape(
            GLAutoDrawable drawable,
            int x,
            int y,
            int width,
            int height
    ) {

        GL2 gl =
                drawable.getGL().getGL2();

        gl.glViewport(
                0,
                0,
                width,
                height
        );

        gl.glMatrixMode(
                GLMatrixFunc.GL_PROJECTION
        );

        gl.glLoadIdentity();

        glu.gluPerspective(
                45,
                (float) width / height,
                0.1,
                200
        );

        gl.glMatrixMode(
                GLMatrixFunc.GL_MODELVIEW
        );
    }

    @Override
    public void dispose(
            GLAutoDrawable drawable
    ) {}

    @Override
    public void mousePressed(
            MouseEvent e
    ) {

        camara.dragging = true;

        camara.lastMouseX =
                e.getX();

        camara.lastMouseY =
                e.getY();
    }

    @Override
    public void mouseReleased(
            MouseEvent e
    ) {

        camara.dragging = false;
    }

    @Override
    public void mouseDragged(
            MouseEvent e
    ) {

        if (camara.dragging) {

            int dx =
                    e.getX()
                            - camara.lastMouseX;

            int dy =
                    e.getY()
                            - camara.lastMouseY;

            camara.yaw +=
                    dx * 0.25f;

            camara.pitch -=
                    dy * 0.25f;

            // límites
            if (camara.pitch > 80)
                camara.pitch = 80;

            if (camara.pitch < -10)
                camara.pitch = -10;

            camara.lastMouseX =
                    e.getX();

            camara.lastMouseY =
                    e.getY();
        }
    }

    @Override
    public void mouseWheelMoved(
            MouseWheelEvent e
    ) {

        camara.zoom +=
                e.getWheelRotation()
                        * 1.5f;

        if (camara.zoom < 10)
            camara.zoom = 10;

        if (camara.zoom > 80)
            camara.zoom = 80;
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    @Override
    public void mouseMoved(MouseEvent e) {}
}
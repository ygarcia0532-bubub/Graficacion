    
package escena3d;

/**
 *
 * @author ygarc
 */
public class Camara {

    // rotación horizontal
    public float yaw = 0f;

    // inclinación vertical
    public float pitch = 25f;

    // distancia cámara
    public float zoom = 35f;

    public int lastMouseX;
    public int lastMouseY;

    public boolean dragging = false;
}
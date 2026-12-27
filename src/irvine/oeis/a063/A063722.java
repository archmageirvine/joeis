package irvine.oeis.a063;

/**
 * A063722 Number of edges in the Platonic solids (in the order tetrahedron, cube, octahedron, dodecahedron, icosahedron).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A063722 extends A063723 {

  /** Construct the sequence. */
  public A063722() {
    super(A063723::edges);
  }
}

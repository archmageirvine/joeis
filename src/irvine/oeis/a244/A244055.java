package irvine.oeis.a244;

import irvine.oeis.a063.A063723;

/**
 * A244055 Number of edges on each face of the Platonic solids (in the order tetrahedron, cube, octahedron, dodecahedron, icosahedron).
 * @author Georg Fischer, Gregory Morse
 */
public class A244055 extends A063723 {

  /** Construct the sequence. */
  public A244055() {
    super((p, q) -> p);
  }
}

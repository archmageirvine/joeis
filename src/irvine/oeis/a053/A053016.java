package irvine.oeis.a053;

import irvine.oeis.a063.A063723;

/**
 * A053016 Numbers of vertices of Platonic solids in the order tetrahedron, octahedron, cube, icosahedron, dodecahedron. Equally, numbers of faces of Platonic solids in the order tetrahedron, cube, octahedron, dodecahedron, icosahedron.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A053016 extends A063723 {

  /** Construct the sequence. */
  public A053016() {
    super((p, q) -> 2L * edges(p, q) / p);
  }
}

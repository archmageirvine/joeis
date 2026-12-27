package irvine.oeis.a244;

import irvine.oeis.a063.A063723;

/**
 * A244951 Minimum number of colors needed to color the faces of the Platonic solids such that no two faces meeting at a common edge share the same color (in the order tetrahedron, cube, octahedron, dodecahedron, icosahedron).
 * @author Georg Fischer, Gregory Morse
 */
public class A244951 extends A063723 {

  /** Construct the sequence. */
  public A244951() {
    // The dual is bipartite for even q. For q=3 it is a triangulation,
    // 3-colorable iff p is even. For q=5 apply Brooks to the cubic dual.
    super((p, q) -> (q & 1) == 0 ? 2 : q == 3 && (p & 1) != 0 ? 4 : 3);
  }
}

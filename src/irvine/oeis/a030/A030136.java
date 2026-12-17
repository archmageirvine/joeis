package irvine.oeis.a030;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A030136 Number of triangular n-ominoes on the icosahedron.
 * @author Georg Fischer
 */
public class A030136 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A030136() {
    super(Graph.DODECAHEDRON, Group.FULL);
  }
}

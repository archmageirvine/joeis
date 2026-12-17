package irvine.oeis.a030;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A030135 Number of pentagonal n-ominoes on the dodecahedron.
 * @author Georg Fischer
 */
public class A030135 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A030135() {
    super(Graph.ICOSAHEDRON, Group.FULL);
  }
}

package irvine.oeis.a030;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A030137 Number of one-sided pentagonal n-ominoes (or pentominoes) on the dodecahedron.
 * @author Georg Fischer
 */
public class A030137 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A030137() {
    super(Graph.ICOSAHEDRON, Group.ROTATIONS);
  }
}

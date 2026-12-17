package irvine.oeis.a030;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A030138 Number of one-sided triangular n-ominoes (or triominoes) on the icosahedron.
 * @author Georg Fischer
 */
public class A030138 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A030138() {
    super(Graph.DODECAHEDRON, Group.ROTATIONS);
  }
}

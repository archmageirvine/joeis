package irvine.oeis.a384;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A384072 Number of connected components of n faces of the snub cube up to the 24 rotations of the snub cube.
 * @author Georg Fischer
 */
public class A384072 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A384072() {
    super(Graph.PENTAGONAL_ICOSITETRAHEDRON, Group.ROTATIONS);
  }
}

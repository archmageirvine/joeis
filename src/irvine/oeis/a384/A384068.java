package irvine.oeis.a384;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A384068 Number of connected components of n faces of the truncated cube up to the 48 rotations and reflections of the truncated cube.
 * @author Georg Fischer
 */
public class A384068 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A384068() {
    super(Graph.TRIAKIS_OCTAHEDRON, Group.FULL);
  }
}

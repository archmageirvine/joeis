package irvine.oeis.a384;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A384104 Number of edge-connected components of n faces of the truncated tetrahedron up to the 24 rotations and reflections of the truncated tetrahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A384104 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A384104() {
    super(Graph.TRIAKIS_TETRAHEDRON, Group.TETRAHEDRAL);
  }
}

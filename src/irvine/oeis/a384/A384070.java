package irvine.oeis.a384;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A384070 Number of connected components of n faces of the rhombicuboctahedron up to the 48 rotations and reflections of the rhombicuboctahedron.
 * @author Georg Fischer
 */
public class A384070 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A384070() {
    super(Graph.DELTOIDAL_ICOSITETRAHEDRON, Group.FULL);
  }
}

package irvine.oeis.a384;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A384069 Number of connected components of n faces of the truncated octahedron up to the 48 rotations and reflections of the truncated octahedron.
 * @author Georg Fischer
 */
public class A384069 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A384069() {
    super(Graph.TETRAKIS_HEXAHEDRON, Group.FULL);
  }
}

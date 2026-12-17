package irvine.oeis.a384;

import irvine.oeis.games.IcosahedralFaces;

/**
 * A384108 Number of connected components of n faces of the truncated dodecahedron up to the 120 rotations and reflections of the truncated dodecahedron.
 * @author Georg Fischer
 */
public class A384108 extends IcosahedralFaces {

  /** Construct the sequence. */
  public A384108() {
    super(Graph.TRIAKIS_ICOSAHEDRON, false);
  }
}

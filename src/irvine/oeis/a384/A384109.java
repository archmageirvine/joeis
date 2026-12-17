package irvine.oeis.a384;

import irvine.oeis.games.IcosahedralFaces;

/**
 * A384109 Number of connected components of n faces of the truncated icosahedron up to the 120 rotations and reflections of the truncated icosahedron.
 * @author Georg Fischer
 */
public class A384109 extends IcosahedralFaces {

  /** Construct the sequence. */
  public A384109() {
    super(Graph.PENTAKIS_DODECAHEDRON, false);
  }
}

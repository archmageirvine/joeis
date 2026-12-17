package irvine.oeis.a384;

import irvine.oeis.games.IcosahedralFaces;

/**
 * A384107 Number of connected components of n faces of the icosidodecahedron up to the 120 rotations and reflections of the icosidodecahedron.
 * @author Georg Fischer
 */
public class A384107 extends IcosahedralFaces {

  /** Construct the sequence. */
  public A384107() {
    super(Graph.RHOMBIC_TRIACONTAHEDRON, false);
  }
}

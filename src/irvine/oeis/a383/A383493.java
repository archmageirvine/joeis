package irvine.oeis.a383;

import irvine.oeis.games.IcosahedralFaces;

/**
 * A383493 Number of polyforms with n cells on the faces of a triakis icosahedron up to rotation.
 * @author Georg Fischer
 */
public class A383493 extends IcosahedralFaces {

  /** Construct the sequence. */
  public A383493() {
    super(Graph.TRUNCATED_DODECAHEDRON, true);
  }
}

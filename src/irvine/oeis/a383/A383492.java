package irvine.oeis.a383;

import irvine.oeis.games.IcosahedralFaces;

/**
 * A383492 Number of polyforms with n cells on the faces of a triakis icosahedron up to rotation and reflection.
 * @author Georg Fischer
 */
public class A383492 extends IcosahedralFaces {

  /** Construct the sequence. */
  public A383492() {
    super(Graph.TRUNCATED_DODECAHEDRON, false);
  }
}

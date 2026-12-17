package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383801 Number of polyforms with n cells on the faces of a triakis octahedron up to rotation.
 * @author Georg Fischer
 */
public class A383801 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383801() {
    super(Graph.TRUNCATED_CUBE, Group.ROTATIONS);
  }
}

package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383800 Number of polyforms with n cells on the faces of a triakis octahedron up to rotation and reflection.
 * @author Georg Fischer
 */
public class A383800 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383800() {
    super(Graph.TRUNCATED_CUBE, Group.FULL);
  }
}

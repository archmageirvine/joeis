package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383825 Number of polyforms with n cells on the faces of a triakis tetrahedron up to rotation and reflection.
 * @author Georg Fischer
 */
public class A383825 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383825() {
    super(Graph.TRUNCATED_TETRAHEDRON, Group.TETRAHEDRAL);
  }
}

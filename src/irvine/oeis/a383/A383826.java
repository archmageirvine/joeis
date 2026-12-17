package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383826 Number of polyforms with n cells on the faces of a triakis tetrahedron up to rotation.
 * @author Georg Fischer
 */
public class A383826 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383826() {
    super(Graph.TRUNCATED_TETRAHEDRON, Group.TETRAHEDRAL_ROTATIONS);
  }
}

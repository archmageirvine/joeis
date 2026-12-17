package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383827 Number of polyforms with n cells on the faces of a tetrakis hexahedron up to tetrahedral symmetry.
 * @author Georg Fischer
 */
public class A383827 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383827() {
    super(Graph.TRUNCATED_OCTAHEDRON, Group.TETRAHEDRAL);
  }
}

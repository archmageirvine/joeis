package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383802 Number of polyforms with n cells on the faces of a tetrakis hexahedron up to rotation and reflection.
 * @author Georg Fischer
 */
public class A383802 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383802() {
    super(Graph.TRUNCATED_OCTAHEDRON, Group.FULL);
  }
}

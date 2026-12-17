package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383803 Number of polyforms with n cells on the faces of a tetrakis hexahedron up to rotation.
 * @author Georg Fischer
 */
public class A383803 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383803() {
    super(Graph.TRUNCATED_OCTAHEDRON, Group.ROTATIONS);
  }
}

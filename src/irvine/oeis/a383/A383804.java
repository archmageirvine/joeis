package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383804 Number of polyforms with n cells on the faces of a deltoidal icositetrahedron up to rotation and reflection.
 * @author Georg Fischer
 */
public class A383804 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383804() {
    super(Graph.RHOMBICUBOCTAHEDRON, Group.FULL);
  }
}

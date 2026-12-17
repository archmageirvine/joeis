package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383805 Number of polyforms with n cells on the faces of a deltoidal icositetrahedron up to rotation.
 * @author Georg Fischer
 */
public class A383805 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383805() {
    super(Graph.RHOMBICUBOCTAHEDRON, Group.ROTATIONS);
  }
}

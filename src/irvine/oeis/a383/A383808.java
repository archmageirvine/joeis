package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383808 Number of polyforms with n cells on the faces of a pentagonal icositetrahedron up to rotation.
 * @author Georg Fischer
 */
public class A383808 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383808() {
    super(Graph.SNUB_CUBE, Group.ROTATIONS);
  }
}

package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383807 Number of polyforms with n cells on the faces of a disdyakis dodecahedron up to rotation.
 * @author Georg Fischer
 */
public class A383807 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383807() {
    super(Graph.TRUNCATED_CUBOCTAHEDRON, Group.ROTATIONS);
  }
}

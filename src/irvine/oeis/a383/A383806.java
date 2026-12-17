package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383806 Number of polyforms with n cells on the faces of a disdyakis dodecahedron up to rotation and reflection.
 * @author Georg Fischer
 */
public class A383806 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383806() {
    super(Graph.TRUNCATED_CUBOCTAHEDRON, Group.FULL);
  }
}

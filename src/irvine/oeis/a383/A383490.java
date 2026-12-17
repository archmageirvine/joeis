package irvine.oeis.a383;

import irvine.oeis.games.IcosahedralFaces;

/**
 * A383490 Number of polyforms with n cells on the faces of a rhombic triacontahedron up to rotation and reflection.
 * @author Georg Fischer
 */
public class A383490 extends IcosahedralFaces {

  /** Construct the sequence. */
  public A383490() {
    super(Graph.ICOSIDODECAHEDRON, false);
  }
}

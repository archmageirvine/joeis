package irvine.oeis.a384;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A384067 Number of edge-connected components of n faces of the cuboctahedron up to the 48 rotations and reflections of the cuboctahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A384067 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A384067() {
    super(Graph.RHOMBIC_DODECAHEDRON, Group.FULL);
  }
}

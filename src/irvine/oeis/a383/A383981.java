package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383981 Number of connected subsets of n edges of the rhombic dodecahedron up to the 48 rotations and reflections of the rhombic dodecahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A383981 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383981() {
    super(Graph.RHOMBIC_DODECAHEDRON, Group.FULL, true);
  }
}

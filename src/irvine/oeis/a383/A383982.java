package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383982 Number of connected subsets of n edges of the cuboctahedron up to the 48 rotations and reflections of the cuboctahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A383982 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383982() {
    super(Graph.CUBOCTAHEDRON, Group.FULL, true);
  }
}

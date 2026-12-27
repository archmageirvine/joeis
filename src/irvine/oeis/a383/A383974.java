package irvine.oeis.a383;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A383974 Number of connected subsets of n edges of the icosahedron up to the 120 rotations and reflections of the icosahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A383974 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A383974() {
    super(Graph.ICOSAHEDRON, Group.FULL, true);
  }
}

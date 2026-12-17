package irvine.oeis.a384;

import irvine.oeis.games.PolyhedralFaces;

/**
 * A384071 Number of connected components of n faces of the truncated cuboctahedron up to the 48 rotations and reflections of the truncated cuboctahedron.
 * @author Georg Fischer
 */
public class A384071 extends PolyhedralFaces {

  /** Construct the sequence. */
  public A384071() {
    super(Graph.DISDYAKIS_DODECAHEDRON, Group.FULL);
  }
}

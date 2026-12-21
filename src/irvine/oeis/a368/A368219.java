package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368219 Table read by antidiagonals: T(n,k) is the number of tilings of the n X k grid up to horizontal and vertical reflections by a tile that is fixed under 180-degree rotation but not horizontal or vertical reflection.
 * @author Gregory Morse
 */
public class A368219 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368219() {
    super(Surface.GRID, Symmetry.BOTH, Symmetry.ROTATION);
  }
}

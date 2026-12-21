package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368218 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k grid up to horizontal and vertical reflections by a tile that is fixed under horizontal reflection only.
 * @author Gregory Morse
 */
public class A368218 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368218() {
    super(Surface.GRID, Symmetry.BOTH, Symmetry.HORIZONTAL);
  }
}

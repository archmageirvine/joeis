package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368222 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k grid up to horizontal reflection by an asymmetric tile.
 * @author Gregory Morse
 */
public class A368222 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368222() {
    super(Surface.GRID, Symmetry.HORIZONTAL, Symmetry.NONE);
  }
}

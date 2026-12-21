package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368257 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to horizontal and vertical reflections by an asymmetric tile.
 * @author Gregory Morse
 */
public class A368257 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368257() {
    super(Surface.CYLINDER, Symmetry.BOTH, Symmetry.NONE);
  }
}

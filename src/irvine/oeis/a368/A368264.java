package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368264 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder by two distinct tiles.
 * @author Gregory Morse
 */
public class A368264 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368264() {
    super(Surface.CYLINDER, Symmetry.NONE, Symmetry.NONE);
  }
}

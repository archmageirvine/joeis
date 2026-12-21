package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368259 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to horizontal reflection by an asymmetric tile.
 * @author Gregory Morse
 */
public class A368259 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368259() {
    super(Surface.CYLINDER, Symmetry.HORIZONTAL, Symmetry.NONE);
  }
}

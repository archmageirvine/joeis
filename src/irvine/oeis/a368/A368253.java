package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368253 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to horizontal and vertical reflections by two tiles that are fixed under these reflections.
 * @author Gregory Morse
 */
public class A368253 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368253() {
    super(Surface.CYLINDER, Symmetry.BOTH, Symmetry.BOTH);
  }
}

package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368258 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to horizontal reflections by two tiles that are each fixed under horizontal reflection.
 * @author Gregory Morse
 */
public class A368258 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368258() {
    super(Surface.CYLINDER, Symmetry.HORIZONTAL, Symmetry.HORIZONTAL);
  }
}

package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368305 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k torus up to horizontal reflections by two tiles that are both fixed under horizontal reflection.
 * @author Gregory Morse
 */
public class A368305 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368305() {
    super(Surface.TORUS, Symmetry.HORIZONTAL, Symmetry.HORIZONTAL);
  }
}

package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368306 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k torus up to horizontal reflections by a tile that is not fixed under horizontal reflection.
 * @author Gregory Morse
 */
public class A368306 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368306() {
    super(Surface.TORUS, Symmetry.HORIZONTAL, Symmetry.NONE);
  }
}

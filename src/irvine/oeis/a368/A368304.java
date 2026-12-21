package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368304 Table read by antidiagonals: T(n,k) is the number of tilings of the n X k torus up to horizontal and vertical reflections by an asymmetric tile.
 * @author Gregory Morse
 */
public class A368304 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368304() {
    super(Surface.TORUS, Symmetry.BOTH, Symmetry.NONE);
  }
}

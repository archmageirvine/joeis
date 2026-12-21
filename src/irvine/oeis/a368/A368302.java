package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368302 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k torus up to horizontal and vertical reflections by a tile that is fixed under horizontal reflections but not vertical reflections.
 * @author Gregory Morse
 */
public class A368302 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368302() {
    super(Surface.TORUS, Symmetry.BOTH, Symmetry.HORIZONTAL);
  }
}

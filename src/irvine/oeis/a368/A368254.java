package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368254 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to horizontal and vertical reflections by a tile that is fixed under horizontal reflections but not vertical reflections.
 * @author Gregory Morse
 */
public class A368254 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368254() {
    super(Surface.CYLINDER, Symmetry.BOTH, Symmetry.HORIZONTAL);
  }
}

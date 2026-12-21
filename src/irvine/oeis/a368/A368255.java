package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368255 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to horizontal and vertical reflections by a tile that is fixed under vertical reflections but not horizontal reflections.
 * @author Gregory Morse
 */
public class A368255 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368255() {
    super(Surface.CYLINDER, Symmetry.BOTH, Symmetry.VERTICAL);
  }
}

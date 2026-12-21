package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368303 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k torus up to horizontal and vertical reflections by a tile that is fixed under 180-degree rotations but not horizontal or vertical reflections.
 * @author Gregory Morse
 */
public class A368303 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368303() {
    super(Surface.TORUS, Symmetry.BOTH, Symmetry.ROTATION);
  }
}

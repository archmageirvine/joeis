package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368256 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to horizontal and vertical reflections by a tile that is fixed under 180-degree rotation but not horizontal or vertical reflections.
 * @author Gregory Morse
 */
public class A368256 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368256() {
    super(Surface.CYLINDER, Symmetry.BOTH, Symmetry.ROTATION);
  }
}

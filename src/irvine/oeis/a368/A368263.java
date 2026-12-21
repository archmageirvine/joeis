package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368263 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to 180-degree rotation by an asymmetric tile.
 * @author Gregory Morse
 */
public class A368263 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368263() {
    super(Surface.CYLINDER, Symmetry.ROTATION, Symmetry.NONE);
  }
}

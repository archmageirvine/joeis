package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368262 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to 180-degree rotation by two tiles that are each fixed under 180-degree rotation.
 * @author Gregory Morse
 */
public class A368262 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368262() {
    super(Surface.CYLINDER, Symmetry.ROTATION, Symmetry.ROTATION);
  }
}

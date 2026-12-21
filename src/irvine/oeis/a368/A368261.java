package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368261 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to vertical reflection by an asymmetric tile.
 * @author Gregory Morse
 */
public class A368261 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368261() {
    super(Surface.CYLINDER, Symmetry.VERTICAL, Symmetry.NONE);
  }
}

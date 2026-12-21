package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368260 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k cylinder up to vertical reflections by two tiles that are each fixed under vertical reflection.
 * @author Gregory Morse
 */
public class A368260 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368260() {
    super(Surface.CYLINDER, Symmetry.VERTICAL, Symmetry.VERTICAL);
  }
}

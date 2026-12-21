package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368307 Table read by antidiagonals: T(n,k) is the number of tilings of the n X k torus up to 180-degree rotation by two tiles that are both fixed under 180-degree rotation.
 * @author Gregory Morse
 */
public class A368307 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368307() {
    super(Surface.TORUS, Symmetry.ROTATION, Symmetry.ROTATION);
  }
}

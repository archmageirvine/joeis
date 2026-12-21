package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368308 Table read by antidiagonals: T(n,k) is the number of tilings of the n X k torus up to 180-degree rotation by a tile that is not fixed under 180-degree rotation.
 * @author Gregory Morse
 */
public class A368308 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368308() {
    super(Surface.TORUS, Symmetry.ROTATION, Symmetry.NONE);
  }
}

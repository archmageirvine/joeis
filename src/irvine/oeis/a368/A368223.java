package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368223 Table read by antidiagonals: T(n,k) is the number of tilings of the n X k grid up to 180-degree rotation by two tiles that are each fixed under 180-degree rotation.
 * @author Gregory Morse
 */
public class A368223 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368223() {
    super(Surface.GRID, Symmetry.ROTATION, Symmetry.ROTATION);
  }
}

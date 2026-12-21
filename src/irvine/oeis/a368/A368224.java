package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368224 Table read by antidiagonals: T(n,k) is the number of tilings of the n X k grid up to 180-degree rotation by an asymmetric tile.
 * @author Gregory Morse
 */
public class A368224 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368224() {
    super(Surface.GRID, Symmetry.ROTATION, Symmetry.NONE);
  }
}

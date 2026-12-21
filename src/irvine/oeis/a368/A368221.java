package irvine.oeis.a368;

import irvine.oeis.triangle.ReflectedTilings;

/**
 * A368221 Table read by downward antidiagonals: T(n,k) is the number of tilings of the n X k grid up to horizontal reflection by two tiles that are each fixed under horizontal reflection.
 * @author Gregory Morse
 */
public class A368221 extends ReflectedTilings {

  /** Construct the sequence. */
  public A368221() {
    super(Surface.GRID, Symmetry.HORIZONTAL, Symmetry.HORIZONTAL);
  }
}

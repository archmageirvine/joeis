package irvine.oeis.a389;

import irvine.oeis.DistinctCompositionDifferences;

/**
 * A389601 Number of integer compositions of n with all distinct 0-prepended first differences.
 * @author Gregory Morse
 */
public class A389601 extends DistinctCompositionDifferences {

  /** Construct the sequence. */
  public A389601() {
    super(0, Boundary.FROM_ZERO, false, false);
  }
}

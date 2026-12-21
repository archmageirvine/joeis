package irvine.oeis.a325;

import irvine.oeis.DistinctCompositionDifferences;

/**
 * A325551 Number of compositions of n with distinct circular differences.
 * @author Gregory Morse
 */
public class A325551 extends DistinctCompositionDifferences {

  /** Construct the sequence. */
  public A325551() {
    super(1, Boundary.CIRCULAR, false, false);
  }
}

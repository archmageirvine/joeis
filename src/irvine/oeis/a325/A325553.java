package irvine.oeis.a325;

import irvine.oeis.DistinctCompositionDifferences;

/**
 * A325553 Number of compositions of n with distinct circular differences up to sign.
 * @author Gregory Morse
 */
public class A325553 extends DistinctCompositionDifferences {

  /** Construct the sequence. */
  public A325553() {
    super(0, Boundary.CIRCULAR, true, false);
  }
}

package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199698 Number of -2..2 arrays x(0..n-1) of n elements with zero sum and no two neighbors equal.
 * @author Gregory Morse
 */
public class A199698 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199698() {
    super(2, Rule.DISTINCT);
  }
}

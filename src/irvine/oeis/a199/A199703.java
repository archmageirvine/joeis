package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199703 Number of -7..7 arrays x(0..n-1) of n elements with zero sum and no two neighbors equal.
 * @author Gregory Morse
 */
public class A199703 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199703() {
    super(7, Rule.DISTINCT);
  }
}

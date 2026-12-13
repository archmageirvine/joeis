package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199845 Number of -6..6 arrays x(0..n-1) of n elements with zero sum and no element more than one greater than the previous.
 * @author Gregory Morse
 */
public class A199845 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199845() {
    super(6, Rule.RISE_AT_MOST_ONE);
  }
}

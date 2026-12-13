package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199842 Number of -3..3 arrays x(0..n-1) of n elements with zero sum and no element more than one greater than the previous.
 * @author Gregory Morse
 */
public class A199842 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199842() {
    super(3, Rule.RISE_AT_MOST_ONE);
  }
}

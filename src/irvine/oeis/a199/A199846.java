package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199846 Number of -7..7 arrays x(0..n-1) of n elements with zero sum and no element more than one greater than the previous.
 * @author Gregory Morse
 */
public class A199846 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199846() {
    super(7, Rule.RISE_AT_MOST_ONE);
  }
}

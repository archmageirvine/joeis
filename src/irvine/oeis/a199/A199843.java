package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199843 Number of -4..4 arrays x(0..n-1) of n elements with zero sum and no element more than one greater than the previous.
 * @author Gregory Morse
 */
public class A199843 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199843() {
    super(4, Rule.RISE_AT_MOST_ONE);
  }
}

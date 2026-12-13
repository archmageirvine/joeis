package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199841 Number of -2..2 arrays x(0..n-1) of n elements with zero sum and no element more than one greater than the previous.
 * @author Gregory Morse
 */
public class A199841 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199841() {
    super(2, Rule.RISE_AT_MOST_ONE);
  }
}

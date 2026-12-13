package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199844 Number of -5..5 arrays x(0..n-1) of n elements with zero sum and no element more than one greater than the previous.
 * @author Gregory Morse
 */
public class A199844 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199844() {
    super(5, Rule.RISE_AT_MOST_ONE);
  }
}

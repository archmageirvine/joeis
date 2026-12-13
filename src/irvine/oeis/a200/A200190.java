package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200190 Number of -6..6 arrays x(0..n-1) of n elements with zero sum, adjacent elements differing by more than one, and elements alternately increasing and decreasing.
 * @author Gregory Morse
 */
public class A200190 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200190() {
    super(6, Rule.ALTERNATING);
  }
}

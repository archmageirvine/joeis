package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200188 Number of -4..4 arrays x(0..n-1) of n elements with zero sum, adjacent elements differing by more than one, and elements alternately increasing and decreasing.
 * @author Gregory Morse
 */
public class A200188 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200188() {
    super(4, Rule.ALTERNATING);
  }
}

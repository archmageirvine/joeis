package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200187 Number of -3..3 arrays x(0..n-1) of n elements with zero sum, adjacent elements differing by more than one, and elements alternately increasing and decreasing.
 * @author Gregory Morse
 */
public class A200187 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200187() {
    super(3, Rule.ALTERNATING);
  }
}

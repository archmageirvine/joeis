package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200191 Number of -7..7 arrays x(0..n-1) of n elements with zero sum, adjacent elements differing by more than one, and elements alternately increasing and decreasing.
 * @author Gregory Morse
 */
public class A200191 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200191() {
    super(7, Rule.ALTERNATING);
  }
}

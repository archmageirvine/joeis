package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200189 Number of -5..5 arrays x(0..n-1) of n elements with zero sum, adjacent elements differing by more than one, and elements alternately increasing and decreasing.
 * @author Gregory Morse
 */
public class A200189 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200189() {
    super(5, Rule.ALTERNATING);
  }
}

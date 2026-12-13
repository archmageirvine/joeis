package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200186 Number of -2..2 arrays x(0..n-1) of n elements with zero sum, adjacent elements differing by more than one, and elements alternately increasing and decreasing.
 * @author Gregory Morse
 */
public class A200186 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200186() {
    super(2, Rule.ALTERNATING);
  }
}

package irvine.oeis.a252;

import irvine.oeis.SignedWindowSum;

/**
 * A252176 Number of length n+2 0..7 arrays with the sum of the maximum minus the minimum of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A252176 extends SignedWindowSum {

  /** Construct the sequence. */
  public A252176() {
    super(7, Score.RANGE);
  }
}

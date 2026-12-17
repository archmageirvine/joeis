package irvine.oeis.a252;

import irvine.oeis.SignedWindowSum;

/**
 * A252174 Number of length n+2 0..5 arrays with the sum of the maximum minus the minimum of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A252174 extends SignedWindowSum {

  /** Construct the sequence. */
  public A252174() {
    super(5, Score.RANGE);
  }
}

package irvine.oeis.a252;

import irvine.oeis.SignedWindowSum;

/**
 * A252173 Number of length n+2 0..4 arrays with the sum of the maximum minus the minimum of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A252173 extends SignedWindowSum {

  /** Construct the sequence. */
  public A252173() {
    super(4, Score.RANGE);
  }
}

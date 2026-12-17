package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250225 Number of length n+1 0..4 arrays with the sum of the cubes of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250225 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250225() {
    super(4, Score.CUBE);
  }
}

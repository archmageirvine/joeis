package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250226 Number of length n+1 0..5 arrays with the sum of the cubes of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250226 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250226() {
    super(5, Score.CUBE);
  }
}

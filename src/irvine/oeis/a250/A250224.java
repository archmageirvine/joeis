package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250224 Number of length n+1 0..3 arrays with the sum of the cubes of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250224 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250224() {
    super(3, Score.CUBE);
  }
}

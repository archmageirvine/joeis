package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250227 Number of length n+1 0..6 arrays with the sum of the cubes of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250227 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250227() {
    super(6, Score.CUBE);
  }
}

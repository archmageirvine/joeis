package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236905 Number of (n+1)X(2+1) 0..3 arrays with the maximum plus the upper median plus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236905 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236905() {
    super(3, 4, 1, 0, 1, 1);
  }
}

package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236900 Number of (n+1)X(6+1) 0..2 arrays with the maximum plus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236900 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236900() {
    super(7, 3, 0, 0, 1, 1);
  }
}

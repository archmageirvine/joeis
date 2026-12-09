package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236797 Number of (n+1)X(7+1) 0..2 arrays with the maximum plus the upper median plus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236797 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236797() {
    super(8, 3, 1, 0, 1, 1);
  }
}

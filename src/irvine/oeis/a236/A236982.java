package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236982 Number of (n+1)X(3+1) 0..3 arrays with the maximum plus the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236982 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236982() {
    super(4, 4, 0, 1, 1, 1);
  }
}

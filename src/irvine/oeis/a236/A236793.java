package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236793 Number of (n+1)X(3+1) 0..2 arrays with the maximum plus the upper median plus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236793 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236793() {
    super(4, 3, 1, 0, 1, 1);
  }
}

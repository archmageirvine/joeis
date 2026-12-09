package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236978 Number of (n+1)X(6+1) 0..3 arrays with the maximum plus the upper median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236978 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236978() {
    super(7, 4, -1, 0, 1, 1);
  }
}

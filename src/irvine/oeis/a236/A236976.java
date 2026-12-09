package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236976 Number of (n+1)X(4+1) 0..3 arrays with the maximum plus the upper median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236976 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236976() {
    super(5, 4, -1, 0, 1, 1);
  }
}

package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236816 Number of (n+1)X(5+1) 0..2 arrays with the maximum plus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236816 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236816() {
    super(6, 3, -1, 1, 0, 1);
  }
}

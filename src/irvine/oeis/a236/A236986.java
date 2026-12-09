package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236986 Number of (n+1)X(7+1) 0..3 arrays with the maximum plus the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236986 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236986() {
    super(8, 4, 0, 1, 1, 1);
  }
}

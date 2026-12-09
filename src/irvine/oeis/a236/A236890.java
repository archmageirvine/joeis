package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236890 Number of (n+1)X(5+1) 0..2 arrays with the maximum plus the upper median minus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236890 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236890() {
    super(6, 3, -1, -1, 1, 1);
  }
}

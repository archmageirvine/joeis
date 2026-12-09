package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236784 Number of (n+1)X(3+1) 0..2 arrays with the upper median plus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236784 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236784() {
    super(4, 3, -1, 1, 1, 0);
  }
}

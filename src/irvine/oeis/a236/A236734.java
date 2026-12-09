package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236734 Number of (n+1)X(5+1) 0..2 arrays with the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236734 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236734() {
    super(6, 3, 0, -1, 1, 0);
  }
}

package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236745 Number of (n+1)X(7+1) 0..2 arrays with the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236745 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236745() {
    super(8, 3, 0, 1, 1, 0);
  }
}

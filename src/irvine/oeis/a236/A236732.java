package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236732 Number of (n+1)X(3+1) 0..2 arrays with the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236732 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236732() {
    super(4, 3, 0, -1, 1, 0);
  }
}

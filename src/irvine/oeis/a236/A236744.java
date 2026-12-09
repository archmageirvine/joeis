package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236744 Number of (n+1)X(6+1) 0..2 arrays with the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236744 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236744() {
    super(7, 3, 0, 1, 1, 0);
  }
}

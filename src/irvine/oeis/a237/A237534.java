package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237534 Number of (n+1)X(3+1) 0..3 arrays with the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237534 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237534() {
    super(4, 4, 0, -1, 1, 0);
  }
}

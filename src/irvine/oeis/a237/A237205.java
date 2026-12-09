package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237205 Number of (n+1)X(2+1) 0..3 arrays with the upper median plus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237205 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237205() {
    super(3, 4, -1, 1, 1, 0);
  }
}

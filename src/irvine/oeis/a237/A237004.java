package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237004 Number of (n+1)X(5+1) 0..3 arrays with the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237004 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237004() {
    super(6, 4, 0, 1, 1, 0);
  }
}

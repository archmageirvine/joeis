package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237006 Number of (n+1)X(7+1) 0..3 arrays with the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237006 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237006() {
    super(8, 4, 0, 1, 1, 0);
  }
}

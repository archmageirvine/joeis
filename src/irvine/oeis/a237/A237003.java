package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237003 Number of (n+1)X(4+1) 0..3 arrays with the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237003 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237003() {
    super(5, 4, 0, 1, 1, 0);
  }
}

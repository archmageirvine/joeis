package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237005 Number of (n+1)X(6+1) 0..3 arrays with the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237005 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237005() {
    super(7, 4, 0, 1, 1, 0);
  }
}

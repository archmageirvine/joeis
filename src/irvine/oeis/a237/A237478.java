package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237478 Number of (n+1)X(5+1) 0..2 arrays with the maximum plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237478 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237478() {
    super(6, 3, 0, 1, 0, 1);
  }
}

package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237476 Number of (n+1)X(3+1) 0..2 arrays with the maximum plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237476 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237476() {
    super(4, 3, 0, 1, 0, 1);
  }
}

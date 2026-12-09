package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237480 Number of (n+1)X(7+1) 0..2 arrays with the maximum plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237480 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237480() {
    super(8, 3, 0, 1, 0, 1);
  }
}

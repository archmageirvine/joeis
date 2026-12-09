package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237477 Number of (n+1)X(4+1) 0..2 arrays with the maximum plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237477 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237477() {
    super(5, 3, 0, 1, 0, 1);
  }
}

package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237145 Number of (n+1)X(3+1) 0..3 arrays with the maximum plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237145 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237145() {
    super(4, 4, 0, 1, 0, 1);
  }
}

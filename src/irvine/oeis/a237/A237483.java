package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237483 Number of (n+1)X(2+1) 0..3 arrays with the maximum plus the minimum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237483 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237483() {
    super(3, 4, 1, -1, 0, 1);
  }
}

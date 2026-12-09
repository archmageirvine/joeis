package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237487 Number of (n+1)X(6+1) 0..3 arrays with the maximum plus the minimum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237487 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237487() {
    super(7, 4, 1, -1, 0, 1);
  }
}

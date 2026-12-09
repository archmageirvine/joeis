package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237208 Number of (n+1)X(5+1) 0..3 arrays with the upper median plus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237208 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237208() {
    super(6, 4, -1, 1, 1, 0);
  }
}

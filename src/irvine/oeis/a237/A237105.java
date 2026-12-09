package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237105 Number of (n+1)X(5+1) 0..2 arrays with the maximum minus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237105 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237105() {
    super(6, 3, 0, 0, -1, 1);
  }
}

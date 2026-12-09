package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237002 Number of (n+1)X(3+1) 0..3 arrays with the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237002 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237002() {
    super(4, 4, 0, 1, 1, 0);
  }
}

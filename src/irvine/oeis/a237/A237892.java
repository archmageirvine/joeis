package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237892 Number of (n+1)X(2+1) 0..3 arrays with the maximum minus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237892 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237892() {
    super(3, 4, 0, 0, -1, 1);
  }
}

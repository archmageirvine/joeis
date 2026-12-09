package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237106 Number of (n+1)X(6+1) 0..2 arrays with the maximum minus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237106 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237106() {
    super(7, 3, 0, 0, -1, 1);
  }
}

package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237336 Number of (n+1)X(4+1) 0..3 arrays with the maximum minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237336 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237336() {
    super(5, 4, -1, 0, 0, 1);
  }
}

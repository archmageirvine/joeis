package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237942 Number of (n+1)X(5+1) 0..2 arrays with the maximum minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237942 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237942() {
    super(6, 3, -1, 0, 0, 1);
  }
}

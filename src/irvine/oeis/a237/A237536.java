package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237536 Number of (n+1)X(5+1) 0..3 arrays with the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237536 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237536() {
    super(6, 4, 0, -1, 1, 0);
  }
}

package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237171 Number of (n+1)X(3+1) 0..3 arrays with the maximum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237171 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237171() {
    super(4, 4, 0, -1, 0, 1);
  }
}

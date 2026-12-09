package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237941 Number of (n+1)X(4+1) 0..2 arrays with the maximum minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237941 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237941() {
    super(5, 3, -1, 0, 0, 1);
  }
}

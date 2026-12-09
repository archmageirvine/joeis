package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237339 Number of (n+1)X(7+1) 0..3 arrays with the maximum minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237339 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237339() {
    super(8, 4, -1, 0, 0, 1);
  }
}

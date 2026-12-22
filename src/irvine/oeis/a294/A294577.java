package irvine.oeis.a294;

import irvine.oeis.LimitedSumOfLikePowersSequence;

/**
 * A294577 Numbers that are the sum of three squares (square 0 allowed) in exactly four ways.
 * @author Gregory Morse
 */
public class A294577 extends LimitedSumOfLikePowersSequence {

  /** Construct the sequence. */
  public A294577() {
    super(2, 3, 4, 0, true, false);
  }
}

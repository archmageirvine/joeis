package irvine.oeis.a294;

import irvine.oeis.LimitedSumOfLikePowersSequence;

/**
 * A294713 Numbers that are the sum of three squares (square 0 allowed) in exactly ten ways.
 * @author Gregory Morse
 */
public class A294713 extends LimitedSumOfLikePowersSequence {

  /** Construct the sequence. */
  public A294713() {
    super(2, 3, 10, 0, true, false);
  }
}

package irvine.oeis.a294;

import irvine.oeis.LimitedSumOfLikePowersSequence;

/**
 * A294712 Numbers that are the sum of three squares (square 0 allowed) in exactly nine ways.
 * @author Gregory Morse
 */
public class A294712 extends LimitedSumOfLikePowersSequence {

  /** Construct the sequence. */
  public A294712() {
    super(2, 3, 9, 0, true, false);
  }
}

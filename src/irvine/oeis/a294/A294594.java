package irvine.oeis.a294;

import irvine.oeis.LimitedSumOfLikePowersSequence;

/**
 * A294594 Numbers that are the sum of three squares (square 0 allowed) in exactly five ways.
 * @author Gregory Morse
 */
public class A294594 extends LimitedSumOfLikePowersSequence {

  /** Construct the sequence. */
  public A294594() {
    super(2, 3, 5, 0, true, false);
  }
}

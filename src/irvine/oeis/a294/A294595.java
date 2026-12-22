package irvine.oeis.a294;

import irvine.oeis.LimitedSumOfLikePowersSequence;

/**
 * A294595 Numbers that are the sum of three squares (square 0 allowed) in exactly six ways.
 * @author Gregory Morse
 */
public class A294595 extends LimitedSumOfLikePowersSequence {

  /** Construct the sequence. */
  public A294595() {
    super(2, 3, 6, 0, true, false);
  }
}

package irvine.oeis.a294;

import irvine.oeis.LimitedSumOfLikePowersSequence;

/**
 * A294710 Numbers that are the sum of three squares (square 0 allowed) in exactly seven ways.
 * @author Gregory Morse
 */
public class A294710 extends LimitedSumOfLikePowersSequence {

  /** Construct the sequence. */
  public A294710() {
    super(2, 3, 7, 0, true, false);
  }
}

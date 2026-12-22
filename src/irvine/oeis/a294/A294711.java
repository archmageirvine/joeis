package irvine.oeis.a294;

import irvine.oeis.LimitedSumOfLikePowersSequence;

/**
 * A294711 Numbers that are the sum of three squares (square 0 allowed) in exactly eight ways.
 * @author Gregory Morse
 */
public class A294711 extends LimitedSumOfLikePowersSequence {

  /** Construct the sequence. */
  public A294711() {
    super(2, 3, 8, 0, true, false);
  }
}

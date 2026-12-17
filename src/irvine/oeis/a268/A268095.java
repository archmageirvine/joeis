package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268095 Number of 3Xn 0..2 arrays with every repeated value in every row not one larger and in every column one larger mod 3 than the previous repeated value, and upper left element zero.
 * @author Gregory Morse
 */
public class A268095 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268095() {
    super(3, 3, Rule.NEXT, Rule.OTHER);
  }
}

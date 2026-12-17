package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268096 Number of 4Xn 0..2 arrays with every repeated value in every row not one larger and in every column one larger mod 3 than the previous repeated value, and upper left element zero.
 * @author Gregory Morse
 */
public class A268096 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268096() {
    super(4, 3, Rule.NEXT, Rule.OTHER);
  }
}

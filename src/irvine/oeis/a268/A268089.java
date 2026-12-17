package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268089 Number of nX4 0..2 arrays with every repeated value in every row not one larger and in every column one larger mod 3 than the previous repeated value, and upper left element zero.
 * @author Gregory Morse
 */
public class A268089 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268089() {
    super(4, 3, Rule.OTHER, Rule.NEXT);
  }
}

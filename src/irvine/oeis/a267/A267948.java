package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267948 Number of nX3 0..2 arrays with every repeated value in every row and column one larger mod 3 than the previous repeated value, and upper left element zero.
 * @author Gregory Morse
 */
public class A267948 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267948() {
    super(3, 3, Rule.NEXT, Rule.NEXT);
  }
}

package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268166 Number of nX3 0..3 arrays with every repeated value in every row and column one larger mod 4 than the previous repeated value, and upper left element zero.
 * @author Gregory Morse
 */
public class A268166 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268166() {
    super(3, 4, Rule.NEXT, Rule.NEXT);
  }
}

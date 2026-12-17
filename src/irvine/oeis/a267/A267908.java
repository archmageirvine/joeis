package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267908 Number of nX4 0..2 arrays with every repeated value in every row unequal to the previous repeated value, and in every column equal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A267908 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267908() {
    super(4, 3, Rule.DIFFERENT, Rule.SAME);
  }
}

package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267663 Number of n X 4 0..1 arrays with every repeated value in every row unequal to the previous repeated value, and in every column equal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A267663 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267663() {
    super(4, 2, Rule.DIFFERENT, Rule.SAME);
  }
}

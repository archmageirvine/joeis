package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267664 Number of nX5 0..1 arrays with every repeated value in every row unequal to the previous repeated value, and in every column equal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A267664 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267664() {
    super(5, 2, Rule.DIFFERENT, Rule.SAME);
  }
}

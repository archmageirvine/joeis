package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267915 Number of 4Xn 0..2 arrays with every repeated value in every row unequal to the previous repeated value, and in every column equal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A267915 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267915() {
    super(4, 3, Rule.SAME, Rule.DIFFERENT);
  }
}

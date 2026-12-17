package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268011 Number of 2 X n 0..n arrays with every repeated value in every row and column unequal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A268011 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268011() {
    super(2, 0, Rule.DIFFERENT, Rule.DIFFERENT);
  }
}

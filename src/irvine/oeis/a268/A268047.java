package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268047 Number of nX3 0..3 arrays with every repeated value in every row unequal to, and in every column equal to, the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A268047 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268047() {
    super(3, 4, Rule.DIFFERENT, Rule.SAME);
  }
}

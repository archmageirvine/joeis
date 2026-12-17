package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268007 Number of nX3 0..3 arrays with every repeated value in every row and column unequal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A268007 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268007() {
    super(3, 4, Rule.DIFFERENT, Rule.DIFFERENT);
  }
}

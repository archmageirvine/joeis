package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268028 Number of 4Xn 0..2 arrays with every repeated value in every row greater than or equal to, and in every column greater than, the previous repeated value.
 * @author Gregory Morse
 */
public class A268028 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268028() {
    super(4, 3, Rule.INCREASING, Rule.WEAK);
  }
}

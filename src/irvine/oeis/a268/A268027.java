package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268027 Number of 3Xn 0..2 arrays with every repeated value in every row greater than or equal to, and in every column greater than, the previous repeated value.
 * @author Gregory Morse
 */
public class A268027 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268027() {
    super(3, 3, Rule.INCREASING, Rule.WEAK);
  }
}

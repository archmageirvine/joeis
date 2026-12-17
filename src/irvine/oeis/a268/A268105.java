package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268105 Number of 2Xn 0..n arrays with every repeated value in every row and column greater than or equal to the previous repeated value.
 * @author Gregory Morse
 */
public class A268105 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268105() {
    super(2, 0, Rule.WEAK, Rule.WEAK);
  }
}

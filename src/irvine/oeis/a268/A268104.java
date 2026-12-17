package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268104 Number of 1Xn 0..n arrays with every repeated value in every row and column greater than or equal to the previous repeated value.
 * @author Gregory Morse
 */
public class A268104 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268104() {
    super(1, 0, Rule.WEAK, Rule.WEAK);
  }
}

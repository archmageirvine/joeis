package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267792 Number of 6Xn 0..1 arrays with every repeated value in every row greater than or equal to, and in every column greater than, the previous repeated value.
 * @author Gregory Morse
 */
public class A267792 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267792() {
    super(6, 2, Rule.INCREASING, Rule.WEAK);
  }
}

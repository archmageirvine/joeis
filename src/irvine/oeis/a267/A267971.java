package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267971 Number of nX3 0..3 arrays with every repeated value in every row greater than or equal to, and in every column greater than, the previous repeated value.
 * @author Gregory Morse
 */
public class A267971 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267971() {
    super(3, 4, Rule.WEAK, Rule.INCREASING);
  }
}

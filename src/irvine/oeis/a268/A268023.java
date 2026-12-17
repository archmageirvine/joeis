package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268023 Number of nX4 0..2 arrays with every repeated value in every row greater than or equal to, and in every column greater than, the previous repeated value.
 * @author Gregory Morse
 */
public class A268023 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268023() {
    super(4, 3, Rule.WEAK, Rule.INCREASING);
  }
}

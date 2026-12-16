package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249228 Number of length n+5 0..3 arrays with no six consecutive terms having two times the sum of any two elements equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249228 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249228() {
    super(4, 6, Condition.MEAN, 2, false);
  }
}

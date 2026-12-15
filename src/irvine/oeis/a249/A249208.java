package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249208
 * @author Gregory Morse
 */
public class A249208 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249208() {
    super(5, 7, Condition.MEAN, 2, false);
  }
}

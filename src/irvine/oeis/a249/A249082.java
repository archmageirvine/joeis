package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249082
 * @author Gregory Morse
 */
public class A249082 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249082() {
    super(6, 6, Condition.MEAN, 2, true);
  }
}

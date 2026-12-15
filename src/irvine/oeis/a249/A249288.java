package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249288
 * @author Gregory Morse
 */
public class A249288 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249288() {
    super(7, 4, Condition.MEAN, 1, false);
  }
}

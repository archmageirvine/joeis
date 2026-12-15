package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249210
 * @author Gregory Morse
 */
public class A249210 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249210() {
    super(7, 7, Condition.MEAN, 2, false);
  }
}

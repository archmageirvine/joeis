package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249196
 * @author Gregory Morse
 */
public class A249196 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249196() {
    super(8, 7, Condition.MEAN, 3, false);
  }
}

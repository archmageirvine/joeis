package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249318
 * @author Gregory Morse
 */
public class A249318 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249318() {
    super(8, 7, Condition.MEAN, 1, false);
  }
}

package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249229
 * @author Gregory Morse
 */
public class A249229 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249229() {
    super(5, 6, Condition.MEAN, 2, false);
  }
}

package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249462
 * @author Gregory Morse
 */
public class A249462 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249462() {
    super(5, 5, Condition.MEAN, 1, false);
  }
}

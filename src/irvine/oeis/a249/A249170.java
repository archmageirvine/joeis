package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249170
 * @author Gregory Morse
 */
public class A249170 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249170() {
    super(8, 7, Condition.MEAN, 3, true);
  }
}

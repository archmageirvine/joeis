package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249000
 * @author Gregory Morse
 */
public class A249000 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249000() {
    super(8, 5, Condition.MEAN, 2, false);
  }
}

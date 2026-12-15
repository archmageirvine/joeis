package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248986
 * @author Gregory Morse
 */
public class A248986 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248986() {
    super(8, 5, Condition.MEAN, 2, true);
  }
}

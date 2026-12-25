package irvine.oeis.a382;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A382218 Fixed points of A382217.
 * @author Gregory Morse
 */
public class A382218 extends FixedPointPositionSequence {
  /** Construct the sequence. */
  public A382218() {
    super(1, new A382217(), 1);
  }
}

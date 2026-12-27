package irvine.oeis.a341;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a340.A340795;

/**
 * A341058 Numbers that have only one divisor that is Brazilian.
 * @author Gregory Morse
 */
public class A341058 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A341058() {
    super(1, 1, new A340795(), 1);
  }
}

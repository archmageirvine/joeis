package irvine.oeis.a340;

import irvine.oeis.FilterPositionSequence;

/**
 * A340852 Numbers that can be factored in such a way that every factor is a divisor of the number of factors.
 * @author Gregory Morse
 */
public class A340852 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A340852() {
    super(1, 1, new A340851(), k -> !k.isZero());
  }
}

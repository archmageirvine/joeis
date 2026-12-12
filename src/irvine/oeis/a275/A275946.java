package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056169;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275946 Number of nonzero digits that are the sole occupants of their slope in factorial base representation: a(n) = A056169(A275734(n)). (See comments for more exact definition.).
 * @author Gregory Morse
 */
public class A275946 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275946() {
    super(0, DirectSequence.create(new A056169()), new A275734());
  }
}

package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056169;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275948 Number of nonzero digits that occur only once in factorial base representation of n: a(n) = A056169(A275735(n)).
 * @author Gregory Morse
 */
public class A275948 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275948() {
    super(0, DirectSequence.create(new A056169()), new A275735());
  }
}

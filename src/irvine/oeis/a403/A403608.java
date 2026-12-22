package irvine.oeis.a403;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.a023.A023416;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A403608 Number of zeros in the binary expansion of the n-th triangular number.
 * @author Gregory Morse
 */
public class A403608 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A403608() {
    super(0, DirectSequence.create(new A023416()), new A000217());
  }
}

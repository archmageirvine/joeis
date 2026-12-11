package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275964 Total number of nonzero digits with multiple occurrences in factorial base representation of n (counted with multiplicity): a(n) = A275812(A275735(n)).
 * @author Gregory Morse
 */
public class A275964 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275964() {
    super(0, DirectSequence.create(new A275812()), new A275735());
  }
}

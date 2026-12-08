package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275850 Number of digits in range [1..A084558(n)] that do not occur in factorial base representation of n: a(n) = A084558(n) - A275806(n).
 * A084558(n) - A275806(n).
 * @author Gregory Morse
 */
public class A275850 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275850() {
    super(0, DirectSequence.create(new A275849()), new A225901());
  }
}

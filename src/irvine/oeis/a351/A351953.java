package irvine.oeis.a351;

import irvine.oeis.DirectSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A351953 a(n) = A351952(A225901(n)).
 * @author Gregory Morse
 */
public class A351953 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A351953() {
    super(0, DirectSequence.create(new A351952()), new A225901());
  }
}

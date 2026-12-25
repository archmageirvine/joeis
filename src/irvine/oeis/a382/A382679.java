package irvine.oeis.a382;

import irvine.oeis.DirectSequence;
import irvine.oeis.a380.A380817;
import irvine.oeis.a381.A381968;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A382679 a(n) = A381968(A380817(n)).
 * @author Gregory Morse
 */
public class A382679 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A382679() {
    super(1, DirectSequence.create(new A380817()), new A381968());
  }
}

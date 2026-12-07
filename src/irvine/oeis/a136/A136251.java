package irvine.oeis.a136;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a070.A070635;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A136251 a(n) = n-th prime reduced modulo the sum of its digits.
 * @author Gregory Morse
 */
public class A136251 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A136251() {
    super(1, DirectSequence.create(new A070635()), new A000040());
  }
}

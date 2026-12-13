package irvine.oeis.a163;

import irvine.oeis.a338.A338086;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163343 Central diagonal of A163334 and A163336.
 * @author Gregory Morse
 */
public class A163343 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163343() {
    super(0, new A163332(), new A338086());
  }
}

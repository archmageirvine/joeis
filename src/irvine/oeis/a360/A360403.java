package irvine.oeis.a360;

import irvine.oeis.DirectSequence;
import irvine.oeis.a026.A026430;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A360403 a(n) = A360393(A026430(n)).
 * @author Gregory Morse
 */
public class A360403 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A360403() {
    super(1, DirectSequence.create(new A360393()), new A026430());
  }
}

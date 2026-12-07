package irvine.oeis.a337;

import irvine.oeis.DirectSequence;
import irvine.oeis.a080.A080224;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A337468 a(n) = A080224(A337386(n)).
 * @author Gregory Morse
 */
public class A337468 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A337468() {
    super(1, DirectSequence.create(new A080224()), new A337386());
  }
}

package irvine.oeis.a218;

import irvine.oeis.DirectSequence;
import irvine.oeis.a213.A213725;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A218550 a(n) = A213725(A218548(n)).
 * @author Gregory Morse
 */
public class A218550 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A218550() {
    super(1, DirectSequence.forceCreate(0, new A213725()), new A218548());
  }
}

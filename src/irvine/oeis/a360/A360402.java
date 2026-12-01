package irvine.oeis.a360;

import irvine.oeis.DirectSequence;
import irvine.oeis.a026.A026430;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A360402 a(n) = A360392(A026430(n)).
 * @author Gregory Morse
 */
public class A360402 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A360402() {
    super(1, DirectSequence.create(new A360392()), new A026430());
  }
}

package irvine.oeis.a143;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A143694 A143692(A143692(n)).
 * @author Gregory Morse
 */
public class A143694 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A143694() {
    super(1, DirectSequence.create(new A143692()), new A143692());
  }
}

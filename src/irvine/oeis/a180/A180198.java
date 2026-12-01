package irvine.oeis.a180;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A180198 a(n) = A180200(A180200(n)).
 * @author Gregory Morse
 */
public class A180198 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A180198() {
    super(0, DirectSequence.create(new A180200()), new A180200());
  }
}

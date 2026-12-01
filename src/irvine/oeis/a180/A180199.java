package irvine.oeis.a180;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A180199 a(n) = A180201(A180201(n)).
 * @author Gregory Morse
 */
public class A180199 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A180199() {
    super(0, DirectSequence.create(new A180201()), new A180201());
  }
}

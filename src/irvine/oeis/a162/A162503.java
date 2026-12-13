package irvine.oeis.a162;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A162503 A162501(A162501(n)).
 * @author Gregory Morse
 */
public class A162503 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A162503() {
    super(1, DirectSequence.create(new A162501()), new A162501());
  }
}

package irvine.oeis.a162;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A162504 A162502(A162502(n)).
 * @author Gregory Morse
 */
public class A162504 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A162504() {
    super(1, DirectSequence.create(new A162502()), new A162502());
  }
}

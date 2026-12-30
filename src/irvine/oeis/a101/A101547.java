package irvine.oeis.a101;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A101547 a(n) = A101545(A101545(n)).
 * @author Gregory Morse
 */
public class A101547 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A101547() {
    super(1, DirectSequence.create(1, new A101545()), new A101545());
  }
}

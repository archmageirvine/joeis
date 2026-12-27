package irvine.oeis.a115;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A115317 a(n) = A115316(A115316(n)).
 * @author Gregory Morse
 */
public class A115317 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A115317() {
    super(1, DirectSequence.create(new A115316()), new A115316());
  }
}

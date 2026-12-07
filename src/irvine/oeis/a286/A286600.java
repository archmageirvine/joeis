package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286600 a(n) = A286622(A193231(n)).
 * @author Gregory Morse
 */
public class A286600 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286600() {
    super(0, DirectSequence.create(new A286622()), new A193231());
  }
}

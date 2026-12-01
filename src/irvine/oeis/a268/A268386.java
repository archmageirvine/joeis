package irvine.oeis.a268;

import irvine.oeis.DirectSequence;
import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A268386 a(n) = A193231(A268387(n)).
 * @author Gregory Morse
 */
public class A268386 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A268386() {
    super(1, DirectSequence.create(new A193231()), new A268387());
  }
}

package irvine.oeis.a245;

import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056539;
import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A245446 Permutation of nonnegative integers: a(n) = A193231(A056539(n)).
 * @author Gregory Morse
 */
public class A245446 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A245446() {
    super(0, DirectSequence.create(new A193231()), new A056539());
  }
}

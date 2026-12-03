package irvine.oeis.a245;

import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056539;
import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A245445 Permutation of nonnegative integers: a(n) = A056539(A193231(n)).
 * @author Gregory Morse
 */
public class A245445 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A245445() {
    super(0, DirectSequence.create(new A056539()), new A193231());
  }
}

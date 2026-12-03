package irvine.oeis.a283;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a250.A250469;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A283465 a(n) = A046523(A250469(n)).
 * @author Gregory Morse
 */
public class A283465 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A283465() {
    super(1, DirectSequence.create(new A046523()), new A250469());
  }
}

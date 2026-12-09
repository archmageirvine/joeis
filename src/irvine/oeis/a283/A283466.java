package irvine.oeis.a283;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a266.A266646;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A283466 a(n) = A046523(A266646(n)).
 * @author Gregory Morse
 */
public class A283466 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A283466() {
    super(1, DirectSequence.create(new A046523()), new A266646());
  }
}

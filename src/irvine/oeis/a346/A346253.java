package irvine.oeis.a346;

import irvine.oeis.DirectSequence;
import irvine.oeis.a328.A328623;
import irvine.oeis.a342.A342002;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A346253 a(n) = A342002(A328623(n)).
 * @author Gregory Morse
 */
public class A346253 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A346253() {
    super(0, DirectSequence.create(new A342002()), new A328623());
  }
}

package irvine.oeis.a360;

import irvine.oeis.DirectSequence;
import irvine.oeis.a356.A356133;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A360404 a(n) = A360392(A356133(n)).
 * @author Gregory Morse
 */
public class A360404 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A360404() {
    super(1, DirectSequence.create(new A360392()), new A356133());
  }
}

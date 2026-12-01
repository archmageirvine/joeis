package irvine.oeis.a360;

import irvine.oeis.DirectSequence;
import irvine.oeis.a356.A356133;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A360405 a(n) = A360393(A356133(n)).
 * @author Gregory Morse
 */
public class A360405 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A360405() {
    super(1, DirectSequence.create(new A360393()), new A356133());
  }
}

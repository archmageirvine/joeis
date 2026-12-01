package irvine.oeis.a360;

import irvine.oeis.DirectSequence;
import irvine.oeis.a356.A356133;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A360401 a(n) = A356133(A360393(n)).
 * @author Gregory Morse
 */
public class A360401 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A360401() {
    super(1, DirectSequence.create(new A356133()), new A360393());
  }
}

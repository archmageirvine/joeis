package irvine.oeis.a267;

import irvine.oeis.a000.A000120;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A267108 a(n) = A000120(A267111(n)).
 * @author Gregory Morse
 */
public class A267108 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A267108() {
    super(1, new A000120(), new A267111());
  }
}

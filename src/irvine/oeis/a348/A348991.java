package irvine.oeis.a348;

import irvine.oeis.a276.A276086;
import irvine.oeis.a333.A333791;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A348991 a(n) = A333791(A276086(n)).
 * @author Gregory Morse
 */
public class A348991 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A348991() {
    super(0, new A333791(), new A276086());
  }
}

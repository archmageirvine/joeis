package irvine.oeis.a278;

import irvine.oeis.a276.A276573;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278265 a(n) = A278509(A276573(n)).
 * @author Gregory Morse
 */
public class A278265 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278265() {
    super(1, new A278509(), new A276573());
  }
}

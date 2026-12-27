package irvine.oeis.a278;

import irvine.oeis.a065.A065338;
import irvine.oeis.a276.A276573;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278498 a(n) = A065338(A276573(n)).
 * @author Gregory Morse
 */
public class A278498 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278498() {
    super(1, new A065338(), new A276573());
  }
}

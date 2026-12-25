package irvine.oeis.a346;

import irvine.oeis.DirectSequence;
import irvine.oeis.a100.A100995;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A346100 a(n) = A100995(gcd(n, A064989(A319626(A324886(n))))).
 * @author Gregory Morse
 */
public class A346100 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A346100() {
    super(1, DirectSequence.create(new A100995()), new A346099());
  }
}

package irvine.oeis.a292;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292395 a(n) = A292394(n)/n^2 for n&gt;=1.
 * @author Gregory Morse
 */
public class A292395 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292395() {
    super(1, new A292394().skip(1), (n, k) -> k.divide((long) n * n));
  }
}

package irvine.oeis.a193;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A193469 a(n) = A193467(n)/n for n&gt;=1.
 * @author Gregory Morse
 */
public class A193469 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A193469() {
    super(1, new A193467().skip(1), (n, t) -> t.divide(n));
  }
}

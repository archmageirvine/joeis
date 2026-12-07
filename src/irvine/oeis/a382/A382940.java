package irvine.oeis.a382;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A382940 a(n) = A382883(n) * n.
 * @author Gregory Morse
 */
public class A382940 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A382940() {
    super(1, new A382883(), (n, v) -> v.multiply(n));
  }
}

package irvine.oeis.a217;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A217618 a(n) = A217578(n)/n.
 * @author Gregory Morse
 */
public class A217618 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A217618() {
    super(1, new A217578(), (n, k) -> k.divide(n));
  }
}

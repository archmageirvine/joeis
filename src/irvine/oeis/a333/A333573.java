package irvine.oeis.a333;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A333573 a(n) = A333572(n)/4.
 * @author Gregory Morse
 */
public class A333573 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A333573() {
    super(new A333572(), v -> v.divide(4));
  }
}

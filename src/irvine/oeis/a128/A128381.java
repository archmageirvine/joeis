package irvine.oeis.a128;

import irvine.oeis.transform.BinomialTransform;

/**
 * A128381 A007318^24 * A000594.
 * @author Gregory Morse
 */
public class A128381 extends A128379 {

  /** Construct the sequence. */
  public A128381() {
    super(0, 24, BinomialTransform::new);
  }
}

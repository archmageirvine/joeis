package irvine.oeis.a112;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112055 a(n) = A112054(n)/6.
 * @author Gregory Morse
 */
public class A112055 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A112055() {
    super(1, new A112054(), k -> k.divide(6));
  }
}

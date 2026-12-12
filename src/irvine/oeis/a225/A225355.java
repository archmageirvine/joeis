package irvine.oeis.a225;

import irvine.oeis.a221.A221565;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A225355 a(n) = A221565(n)/4.
 * @author Gregory Morse
 */
public class A225355 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A225355() {
    super(0, new A221565(), k -> k.divide(4));
  }
}

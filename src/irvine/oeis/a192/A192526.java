package irvine.oeis.a192;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192526 a(n) = A192525(n)/2.
 * @author Gregory Morse
 */
public class A192526 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192526() {
    super(1, new A192525(), k -> k.divide(3));
  }
}

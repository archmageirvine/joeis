package irvine.oeis.a089;

import irvine.oeis.transform.InvertTransform;

/**
 * A089836 INVERT transform of A089835.
 * @author Gregory Morse
 */
public class A089836 extends InvertTransform {

  /** Construct the sequence. */
  public A089836() {
    super(0, new A089835());
    super.next();
    setOffset(1);
  }
}

package irvine.oeis.a157;

import irvine.oeis.a000.A000055;
import irvine.oeis.transform.InvertTransform;

/**
 * A157904 INVERT transform of A000055.
 * @author Gregory Morse
 */
public class A157904 extends InvertTransform {

  /** Construct the sequence. */
  public A157904() {
    super(0, new A000055().prepend(0));
    super.next();
  }
}

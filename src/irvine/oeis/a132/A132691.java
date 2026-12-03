package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132691 Column 0 of triangle A132690.
 * @author Gregory Morse
 */
public class A132691 extends TriangleSelector {

  /** Construct the sequence. */
  public A132691() {
    super(0, new A132690(), 0, n -> new int[] {n, 0});
  }
}

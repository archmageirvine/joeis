package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132693 Column 2 of triangle A132690.
 * @author Gregory Morse
 */
public class A132693 extends TriangleSelector {

  /** Construct the sequence. */
  public A132693() {
    super(0, new A132690(), 0, n -> new int[] {n + 2, 2});
  }
}

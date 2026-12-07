package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132694 Column 3 of triangle A132690.
 * @author Gregory Morse
 */
public class A132694 extends TriangleSelector {

  /** Construct the sequence. */
  public A132694() {
    super(0, new A132690(), 0, n -> new int[] {n + 3, 3});
  }
}

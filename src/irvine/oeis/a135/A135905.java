package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135905 Column 3 of triangle A135902.
 * @author Gregory Morse
 */
public class A135905 extends TriangleSelector {

  /** Construct the sequence. */
  public A135905() {
    super(0, new A135902(), 0, n -> new int[] {n + 3, 3});
  }
}

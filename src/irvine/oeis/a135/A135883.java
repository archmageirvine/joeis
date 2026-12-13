package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135883 Column 2 of triangle A135880.
 * @author Gregory Morse
 */
public class A135883 extends TriangleSelector {

  /** Construct the sequence. */
  public A135883() {
    super(0, new A135880(), 0, 0, n -> new int[] {n + 2, 2}, true);
  }
}

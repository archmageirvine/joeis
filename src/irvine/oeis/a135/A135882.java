package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135882 Column 1 of triangle A135880.
 * @author Gregory Morse
 */
public class A135882 extends TriangleSelector {

  /** Construct the sequence. */
  public A135882() {
    super(0, new A135880(), 0, 0, n -> new int[] {n + 1, 1}, true);
  }
}

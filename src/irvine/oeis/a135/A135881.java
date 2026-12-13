package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135881 Column 0 of triangle A135880.
 * @author Gregory Morse
 */
public class A135881 extends TriangleSelector {

  /** Construct the sequence. */
  public A135881() {
    super(0, new A135880(), 0, 0, n -> new int[] {n, 0}, true);
  }
}

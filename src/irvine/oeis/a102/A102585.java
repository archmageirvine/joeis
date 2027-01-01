package irvine.oeis.a102;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A102585 Column 0 of triangular matrix A102583, in which row n is formed from the first differences of row (n-1) of its inverse matrix square.
 * @author Gregory Morse
 */
public class A102585 extends TriangleSelector {

  /** Construct the sequence. */
  public A102585() {
    super(0, new A102583(), 0, n -> new int[] {n, 0});
  }
}

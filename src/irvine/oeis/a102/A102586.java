package irvine.oeis.a102;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A102586 Column 1 of triangular matrix A102583, in which row n is formed from the first differences of row (n-1) of its inverse matrix square.
 * @author Gregory Morse
 */
public class A102586 extends TriangleSelector {

  /** Construct the sequence. */
  public A102586() {
    super(0, new A102583(), 0, n -> new int[] {n + 1, 1});
  }
}

package irvine.oeis.a102;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A102226 Column 0 of triangular matrix A102225, in which row k is formed from the first differences of row (k-1) of its matrix square (A102228).
 * @author Gregory Morse
 */
public class A102226 extends TriangleSelector {

  /** Construct the sequence. */
  public A102226() {
    super(0, new A102225(), 0, n -> new int[] {n, 0});
  }
}

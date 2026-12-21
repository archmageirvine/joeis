package irvine.oeis.a102;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A102921 Column 0 of triangle A102920, which equals the matrix square of A102098.
 * @author Gregory Morse
 */
public class A102921 extends TriangleSelector {

  /** Construct the sequence. */
  public A102921() {
    super(0, new A102920(), 0, n -> new int[] {n, 0});
  }
}

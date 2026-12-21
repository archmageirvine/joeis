package irvine.oeis.a102;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A102102 Column 0 of triangular matrix A102101, which shifts upward to exclude the main diagonal under matrix fourth power.
 * @author Gregory Morse
 */
public class A102102 extends TriangleSelector {

  /** Construct the sequence. */
  public A102102() {
    super(0, new A102101(), 0, n -> new int[] {n, 0});
  }
}

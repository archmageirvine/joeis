package irvine.oeis.a152;

import irvine.oeis.triangle.Product;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A152404 Column 1 of matrix square of triangle A152400; also, column 3 of square array A152405.
 * @author Gregory Morse
 */
public class A152404 extends TriangleSelector {

  /** Construct the sequence. */
  public A152404() {
    super(0, new Product(new A152400(), new A152400()), 0, n -> new int[] {n + 1, 1});
  }
}

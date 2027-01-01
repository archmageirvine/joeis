package irvine.oeis.a102;

import irvine.oeis.triangle.Product;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A102224 Column 0 of the matrix square of A102220, which equals the lower triangular matrix: [2*I - A008459]^(-1).
 * @author Gregory Morse
 */
public class A102224 extends TriangleSelector {

  /** Construct the sequence. */
  public A102224() {
    super(0, new Product(0, new A102220(), new A102220()), 0, n -> new int[] {n, 0});
  }
}

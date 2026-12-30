package irvine.oeis.a224;

import irvine.oeis.triangle.Product;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A224799 Column 0 of the matrix square of triangle A224798.
 * @author Gregory Morse
 */
public class A224799 extends TriangleSelector {

  /** Construct the sequence. */
  public A224799() {
    super(0, new Product(new A224798(), new A224798()), 0, n -> new int[] {n, 0});
  }
}

package irvine.oeis.a246;

import irvine.oeis.triangle.Product;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A246386 Column 0 of triangular matrix defined by exp(L) where L(n,k) = C(2*n, 2*k+1).
 * @author Gregory Morse
 */
public class A246386 extends TriangleSelector {

  /** Construct the sequence. */
  public A246386() {
    super(0, new Product(new A246381(), new A246381()), 0, n -> new int[] {n, 0});
  }
}

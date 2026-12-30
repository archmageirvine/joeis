package irvine.oeis.a246;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A246383 Column 1 of triangular matrix A246381 = exp(L) where L(n,k) = C(2*n, 2*k+1)/2.
 * @author Gregory Morse
 */
public class A246383 extends TriangleSelector {

  /** Construct the sequence. */
  public A246383() {
    super(0, new A246381(), 0, n -> new int[] {n + 1, 1});
  }
}

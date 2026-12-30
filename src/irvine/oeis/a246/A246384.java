package irvine.oeis.a246;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A246384 Column 2 of triangular matrix A246381 = exp(L) where L(n,k) = C(2*n, 2*k+1)/2.
 * @author Gregory Morse
 */
public class A246384 extends TriangleSelector {

  /** Construct the sequence. */
  public A246384() {
    super(0, new A246381(), 0, n -> new int[] {n + 2, 2});
  }
}

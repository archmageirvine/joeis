package irvine.oeis.a101;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A101899 Column 2 of triangular matrix A101897, in which column k equals column 0 of A101897^(k+1) and where the n-th row sums are zero for n&gt;0.
 * n-th row sums are zero for n&gt;0.
 * @author Gregory Morse
 */
public class A101899 extends TriangleSelector {

  /** Construct the sequence. */
  public A101899() {
    super(0, new A101897(), 0, n -> new int[] {n + 2, 2});
  }
}

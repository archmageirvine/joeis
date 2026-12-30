package irvine.oeis.a109;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A109317 Column 0 of triangle T=A109316 where T(n,k) = [T^2](n-1,k) + [T^2](n-2,k-1) and T^2 is the matrix square of T.
 * @author Gregory Morse
 */
public class A109317 extends TriangleSelector {

  /** Construct the sequence. */
  public A109317() {
    super(0, new A109316(), 0, n -> new int[] {n, 0});
  }
}

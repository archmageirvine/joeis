package irvine.oeis.a109;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A109318 Column 2 of triangle T=A109316 where T(n,k) = [T^2](n-1,k) + [T^2](n-2,k-1) and T^2 is the matrix square of A109316.
 * @author Gregory Morse
 */
public class A109318 extends TriangleSelector {

  /** Construct the sequence. */
  public A109318() {
    super(0, new A109316(), 0, n -> new int[] {n + 2, 2});
  }
}

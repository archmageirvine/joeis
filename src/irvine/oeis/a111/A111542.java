package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111542 Column 1 of triangle A111541, which is the matrix logarithm of A111536.
 * @author Gregory Morse
 */
public class A111542 extends TriangleSelector {

  /** Construct the sequence. */
  public A111542() {
    super(0, new A111541(), 0, n -> new int[] {n + 1, 1});
  }
}

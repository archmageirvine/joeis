package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111543 Column 2 of triangle A111541, which is the matrix logarithm of A111536.
 * @author Gregory Morse
 */
public class A111543 extends TriangleSelector {

  /** Construct the sequence. */
  public A111543() {
    super(0, new A111541(), 0, n -> new int[] {n + 2, 2});
  }
}

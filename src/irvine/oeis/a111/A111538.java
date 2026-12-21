package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111538 Column 2 of triangle A111536; also equals column 0 of triangle A111541, which is the matrix log of triangle A111536.
 * @author Gregory Morse
 */
public class A111538 extends TriangleSelector {

  /** Construct the sequence. */
  public A111538() {
    super(0, new A111536(), 0, n -> new int[] {n + 2, 2});
  }
}

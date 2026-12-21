package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111557 Column 4 of triangle A111553; also found in column 0 of triangle A111560, which equals the matrix logarithm of A111553.
 * @author Gregory Morse
 */
public class A111557 extends TriangleSelector {

  /** Construct the sequence. */
  public A111557() {
    super(0, new A111553(), 0, n -> new int[] {n + 4, 4});
  }
}

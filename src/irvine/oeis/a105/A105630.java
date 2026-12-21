package irvine.oeis.a105;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A105630 Column 0 of triangle A105629, which is the matrix logarithm of triangle A105623.
 * @author Gregory Morse
 */
public class A105630 extends TriangleSelector {

  /** Construct the sequence. */
  public A105630() {
    super(0, new A105629(), 0, n -> new int[] {n, 0});
  }
}

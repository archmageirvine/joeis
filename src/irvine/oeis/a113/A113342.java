package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113342 Column 2 of triangle A113340, also equals column 0 of A113340^5.
 * @author Gregory Morse
 */
public class A113342 extends TriangleSelector {

  /** Construct the sequence. */
  public A113342() {
    super(0, new A113340(), 0, n -> new int[] {n + 2, 2});
  }
}

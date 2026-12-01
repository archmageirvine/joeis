package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113344 Column 4 of triangle A113340, also equals column 0 of A113340^9.
 * @author Gregory Morse
 */
public class A113344 extends TriangleSelector {

  /** Construct the sequence. */
  public A113344() {
    super(0, new A113340(), 0, n -> new int[] {n + 4, 4});
  }
}

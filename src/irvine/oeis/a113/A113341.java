package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113341 Column 1 of triangle A113340, also equals column 0 of A113340^3.
 * @author Gregory Morse
 */
public class A113341 extends TriangleSelector {

  /** Construct the sequence. */
  public A113341() {
    super(0, new A113340(), 0, n -> new int[] {n + 1, 1});
  }
}

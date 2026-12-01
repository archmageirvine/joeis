package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113388 Column 0 of triangle A113387, also equals column 0 of A113389^2.
 * @author Gregory Morse
 */
public class A113388 extends TriangleSelector {

  /** Construct the sequence. */
  public A113388() {
    super(0, new A113387(), 0, n -> new int[] {n, 0});
  }
}

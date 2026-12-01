package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113357 Column 1 of triangle A113355, also equals column 0 of A113355^2.
 * @author Gregory Morse
 */
public class A113357 extends TriangleSelector {

  /** Construct the sequence. */
  public A113357() {
    super(0, new A113355(), 0, n -> new int[] {n + 1, 1});
  }
}

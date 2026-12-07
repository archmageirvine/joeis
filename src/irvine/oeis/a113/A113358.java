package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113358 Column 2 of triangle A113355, also equals column 0 of A113355^3.
 * @author Gregory Morse
 */
public class A113358 extends TriangleSelector {

  /** Construct the sequence. */
  public A113358() {
    super(0, new A113355(), 0, n -> new int[] {n + 2, 2});
  }
}

package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113364 Column 4 of triangle A113360, also equals column 1 of A113360^3.
 * @author Gregory Morse
 */
public class A113364 extends TriangleSelector {

  /** Construct the sequence. */
  public A113364() {
    super(0, new A113360(), 0, n -> new int[] {n + 4, 4});
  }
}

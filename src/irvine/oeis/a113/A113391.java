package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113391 Column 2 of triangle A113389, also equals column 0 of A113370^9.
 * @author Gregory Morse
 */
public class A113391 extends TriangleSelector {

  /** Construct the sequence. */
  public A113391() {
    super(0, new A113389(), 0, n -> new int[] {n + 2, 2});
  }
}

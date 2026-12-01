package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113390 Column 1 of triangle A113389, also equals column 0 of A113370^6.
 * @author Gregory Morse
 */
public class A113390 extends TriangleSelector {

  /** Construct the sequence. */
  public A113390() {
    super(0, new A113389(), 0, n -> new int[] {n + 1, 1});
  }
}

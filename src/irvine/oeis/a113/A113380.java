package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113380 Column 1 of triangle A113378, also equals column 0 of A113389^4.
 * @author Gregory Morse
 */
public class A113380 extends TriangleSelector {

  /** Construct the sequence. */
  public A113380() {
    super(0, new A113378(), 0, n -> new int[] {n + 1, 1});
  }
}

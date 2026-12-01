package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113372 Column 2 of triangle A113370, also equals column 0 of A113370^7.
 * @author Gregory Morse
 */
public class A113372 extends TriangleSelector {

  /** Construct the sequence. */
  public A113372() {
    super(0, new A113370(), 0, n -> new int[] {n + 2, 2});
  }
}

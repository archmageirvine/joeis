package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113363 Column 3 of triangle A113360, also equals column 1 of A113340^7.
 * @author Gregory Morse
 */
public class A113363 extends TriangleSelector {

  /** Construct the sequence. */
  public A113363() {
    super(0, new A113360(), 0, n -> new int[] {n + 3, 3});
  }
}

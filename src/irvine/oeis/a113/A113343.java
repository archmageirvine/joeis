package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113343 Column 3 of triangle A113340, also equals column 0 of A113340^7.
 * @author Gregory Morse
 */
public class A113343 extends TriangleSelector {

  /** Construct the sequence. */
  public A113343() {
    super(0, new A113340(), 0, n -> new int[] {n + 3, 3});
  }
}

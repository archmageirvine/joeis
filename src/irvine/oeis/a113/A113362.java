package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113362 Column 2 of triangle A113360, also equals column 1 of A113340^5.
 * @author Gregory Morse
 */
public class A113362 extends TriangleSelector {

  /** Construct the sequence. */
  public A113362() {
    super(0, new A113360(), 0, n -> new int[] {n + 2, 2});
  }
}

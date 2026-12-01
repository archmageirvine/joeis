package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113386 Column 1 of triangle A113384, also equals column 0 of A113381^5.
 * @author Gregory Morse
 */
public class A113386 extends TriangleSelector {

  /** Construct the sequence. */
  public A113386() {
    super(0, new A113384(), 0, n -> new int[] {n + 1, 1});
  }
}

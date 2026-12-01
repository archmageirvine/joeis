package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113347 Column 1 of triangle A113345, also equals column 0 of A113350^3.
 * @author Gregory Morse
 */
public class A113347 extends TriangleSelector {

  /** Construct the sequence. */
  public A113347() {
    super(0, new A113345(), 0, n -> new int[] {n + 1, 1});
  }
}

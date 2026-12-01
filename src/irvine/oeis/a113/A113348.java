package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113348 Column 2 of triangle A113345, also equals column 0 of A113350^5.
 * @author Gregory Morse
 */
public class A113348 extends TriangleSelector {

  /** Construct the sequence. */
  public A113348() {
    super(0, new A113345(), 0, n -> new int[] {n + 2, 2});
  }
}

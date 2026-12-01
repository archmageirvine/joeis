package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113356 Column 0 of triangle A113355, which is the matrix square of A113350.
 * @author Gregory Morse
 */
public class A113356 extends TriangleSelector {

  /** Construct the sequence. */
  public A113356() {
    super(0, new A113355(), 0, n -> new int[] {n, 0});
  }
}

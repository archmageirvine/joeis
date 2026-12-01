package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113383 Column 2 of triangle A113381, also equals column 0 of A113370^8.
 * @author Gregory Morse
 */
public class A113383 extends TriangleSelector {

  /** Construct the sequence. */
  public A113383() {
    super(0, new A113381(), 0, n -> new int[] {n + 2, 2});
  }
}

package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113382 Column 1 of triangle A113381, also equals column 0 of A113370^5.
 * @author Gregory Morse
 */
public class A113382 extends TriangleSelector {

  /** Construct the sequence. */
  public A113382() {
    super(0, new A113381(), 0, n -> new int[] {n + 1, 1});
  }
}

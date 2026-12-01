package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113361 Column 1 of triangle A113360, which equals the matrix cube of triangle A113340.
 * @author Gregory Morse
 */
public class A113361 extends TriangleSelector {

  /** Construct the sequence. */
  public A113361() {
    super(0, new A113360(), 0, n -> new int[] {n + 1, 1});
  }
}

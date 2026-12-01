package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113371 Column 1 of triangle A113370, also equals column 0 of A113370^4.
 * @author Gregory Morse
 */
public class A113371 extends TriangleSelector {

  /** Construct the sequence. */
  public A113371() {
    super(0, new A113370(), 0, n -> new int[] {n + 1, 1});
  }
}

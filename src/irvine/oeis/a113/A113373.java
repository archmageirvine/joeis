package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113373 Column 3 of triangle A113370, also equals column 0 of A113370^10.
 * @author Gregory Morse
 */
public class A113373 extends TriangleSelector {

  /** Construct the sequence. */
  public A113373() {
    super(0, new A113370(), 0, n -> new int[] {n + 3, 3});
  }
}

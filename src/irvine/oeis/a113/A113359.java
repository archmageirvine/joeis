package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113359 Column 3 of triangle A113355, also equals column 0 of A113355^4.
 * @author Gregory Morse
 */
public class A113359 extends TriangleSelector {

  /** Construct the sequence. */
  public A113359() {
    super(0, new A113355(), 0, n -> new int[] {n + 3, 3});
  }
}

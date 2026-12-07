package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113091 Column 1 of triangle A113090.
 * @author Gregory Morse
 */
public class A113091 extends TriangleSelector {

  /** Construct the sequence. */
  public A113091() {
    super(1, new A113090(), 0, n -> new int[] {n, 1});
  }
}

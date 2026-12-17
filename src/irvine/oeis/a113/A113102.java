package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113102 Column 1 of triangle A113101.
 * @author Gregory Morse
 */
public class A113102 extends TriangleSelector {

  /** Construct the sequence. */
  public A113102() {
    super(1, new A113101(), 0, n -> new int[] {n, 1});
  }
}

package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113385 Column 0 of triangle A113384.
 * @author Gregory Morse
 */
public class A113385 extends TriangleSelector {

  /** Construct the sequence. */
  public A113385() {
    super(0, new A113384(), 0, n -> new int[] {n, 0});
  }
}

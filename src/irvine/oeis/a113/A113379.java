package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113379 Column 0 of triangle A113378, also equals column 0 of A113389.
 * @author Gregory Morse
 */
public class A113379 extends TriangleSelector {

  /** Construct the sequence. */
  public A113379() {
    super(0, new A113378(), 0, n -> new int[] {n, 0});
  }
}

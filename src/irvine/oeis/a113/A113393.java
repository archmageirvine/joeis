package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113393 Column 1 of triangle A113392, also equals column 0 of A113381^6.
 * @author Gregory Morse
 */
public class A113393 extends TriangleSelector {

  /** Construct the sequence. */
  public A113393() {
    super(0, new A113392(), 0, n -> new int[] {n + 1, 1});
  }
}

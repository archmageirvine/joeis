package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113994 Column 2 of triangle A113993, also equals column 0 of A113983^3.
 * @author Gregory Morse
 */
public class A113994 extends TriangleSelector {

  /** Construct the sequence. */
  public A113994() {
    super(0, new A113993(), 0, n -> new int[] {n + 2, 2});
  }
}

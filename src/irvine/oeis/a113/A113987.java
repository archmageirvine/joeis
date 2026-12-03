package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113987 Column 4 of triangle A113983; also a(n) = A113983(n+3,3) + [A113983^2](n+2,3).
 * @author Gregory Morse
 */
public class A113987 extends TriangleSelector {

  /** Construct the sequence. */
  public A113987() {
    super(0, new A113983(), 0, n -> new int[] {n + 4, 4});
  }
}

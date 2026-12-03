package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113986 Column 3 of triangle A113983; also a(n) = A113983(n+2,2) + [A113983^2](n+1,2).
 * @author Gregory Morse
 */
public class A113986 extends TriangleSelector {

  /** Construct the sequence. */
  public A113986() {
    super(0, new A113983(), 0, n -> new int[] {n + 3, 3});
  }
}

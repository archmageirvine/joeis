package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113984 Column 1 of triangle A113983, also a(n) = [A113983^2](n-1,0) + 1.
 * @author Gregory Morse
 */
public class A113984 extends TriangleSelector {

  /** Construct the sequence. */
  public A113984() {
    super(0, new A113983(), 0, n -> new int[] {n + 1, 1});
  }
}

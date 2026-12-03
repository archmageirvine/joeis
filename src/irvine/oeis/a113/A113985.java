package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113985 Column 2 of triangle A113983; also a(n) = A113983(n+1,1) + [A113983^2](n,1).
 * @author Gregory Morse
 */
public class A113985 extends TriangleSelector {

  /** Construct the sequence. */
  public A113985() {
    super(0, new A113983(), 0, n -> new int[] {n + 2, 2});
  }
}

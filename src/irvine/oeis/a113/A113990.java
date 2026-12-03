package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113990 Column 1 of triangle A113988, which is the matrix square of A113983: a(n) = [A113983^2](n+1,1).
 * @author Gregory Morse
 */
public class A113990 extends TriangleSelector {

  /** Construct the sequence. */
  public A113990() {
    super(0, new A113988(), 0, n -> new int[] {n + 1, 1});
  }
}

package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113991 Column 2 of triangle A113988, which is the matrix square of A113983: a(n) = [A113983^2](n+2,2).
 * @author Gregory Morse
 */
public class A113991 extends TriangleSelector {

  /** Construct the sequence. */
  public A113991() {
    super(0, new A113988(), 0, n -> new int[] {n + 2, 2});
  }
}

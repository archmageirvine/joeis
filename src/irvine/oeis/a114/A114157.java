package irvine.oeis.a114;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A114157 Column 0 of triangle A114156, which is the matrix inverse of A113370.
 * @author Gregory Morse
 */
public class A114157 extends TriangleSelector {

  /** Construct the sequence. */
  public A114157() {
    super(0, new A114156(), 0, n -> new int[] {n, 0});
  }
}

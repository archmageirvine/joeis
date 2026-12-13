package irvine.oeis.a102;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A102056 Column 2 of A102054, the matrix inverse of A060083 (Euler polynomials).
 * @author Gregory Morse
 */
public class A102056 extends TriangleSelector {

  /** Construct the sequence. */
  public A102056() {
    super(0, new A102054(), 0, n -> new int[] {n + 2, 2});
  }
}

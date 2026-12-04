package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118042 Column 1 of triangle A118040, which is the matrix square of triangle A118032; also equals a bisection of A118034, which is column 1 of A118032.
 * A118034, which is column 1 of A118032.
 * @author Gregory Morse
 */
public class A118042 extends TriangleSelector {

  /** Construct the sequence. */
  public A118042() {
    super(0, new A118040(), 0, n -> new int[] {n + 1, 1});
  }
}

package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118041 Column 0 of triangle A118040, which is the matrix square of triangle A118032; also equals a bisection of A118033, which is column 0 of A118032.
 * A118033, which is column 0 of A118032.
 * @author Gregory Morse
 */
public class A118041 extends TriangleSelector {

  /** Construct the sequence. */
  public A118041() {
    super(0, new A118040(), 0, n -> new int[] {n, 0});
  }
}

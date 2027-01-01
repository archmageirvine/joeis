package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118023 Column 0 of triangle A118022, where the matrix square of A118022 shifts each column up 1 row, dropping the main diagonal of powers of 2.
 * @author Gregory Morse
 */
public class A118023 extends TriangleSelector {

  /** Construct the sequence. */
  public A118023() {
    super(0, new A118022(), 0, n -> new int[] {n, 0});
  }
}

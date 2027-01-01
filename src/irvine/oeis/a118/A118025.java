package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118025 Column 0 of triangle A118024; also, column 0 of the matrix square of A118024 equals this sequence shifted 1 place left.
 * @author Gregory Morse
 */
public class A118025 extends TriangleSelector {

  /** Construct the sequence. */
  public A118025() {
    super(0, new A118024(), 0, n -> new int[] {n, 0});
  }
}

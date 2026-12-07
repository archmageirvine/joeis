package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118034 Column 1 of triangle A118032, where column 1 of the matrix square of A118032 forms a bisection of this sequence.
 * sequence.
 * @author Gregory Morse
 */
public class A118034 extends TriangleSelector {

  /** Construct the sequence. */
  public A118034() {
    super(0, new A118032(), 0, n -> new int[] {n + 1, 1});
  }
}

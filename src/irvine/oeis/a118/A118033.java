package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118033 Column 0 of triangle A118032, where column 0 of the matrix square of A118032 forms a bisection of this sequence.
 * sequence.
 * @author Gregory Morse
 */
public class A118033 extends TriangleSelector {

  /** Construct the sequence. */
  public A118033() {
    super(0, new A118032(), 0, n -> new int[] {n, 0});
  }
}

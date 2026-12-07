package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118035 Column 2 of triangle A118032, where column 2 of the matrix square of A118032 forms a bisection of this sequence.
 * sequence.
 * @author Gregory Morse
 */
public class A118035 extends TriangleSelector {

  /** Construct the sequence. */
  public A118035() {
    super(0, new A118032(), 0, n -> new int[] {n + 2, 2});
  }
}

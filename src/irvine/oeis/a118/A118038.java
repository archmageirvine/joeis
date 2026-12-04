package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118038 Central terms of triangle A118032, where the matrix square of A118032 forms a diagonal bisection of A118032.
 * A118032.
 * @author Gregory Morse
 */
public class A118038 extends TriangleSelector {

  /** Construct the sequence. */
  public A118038() {
    super(0, new A118032(), 0, n -> new int[] {2 * n, n});
  }
}

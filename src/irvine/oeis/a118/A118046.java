package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118046 Column 0 of triangle A118045; also equals a bisection of A118033, which is column 0 of A118032.
 * @author Gregory Morse
 */
public class A118046 extends TriangleSelector {

  /** Construct the sequence. */
  public A118046() {
    super(0, new A118032(), 0, n -> new int[] {2 * n + 1, 0});
  }
}

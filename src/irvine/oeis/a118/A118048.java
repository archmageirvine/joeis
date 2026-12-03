package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118048 Column 2 of triangle A118045; also equals a bisection of A118035, which is column 2 of A118032.
 * @author Gregory Morse
 */
public class A118048 extends TriangleSelector {

  /** Construct the sequence. */
  public A118048() {
    super(0, new A118032(), 0, n -> new int[] {2 * n + 3, 2});
  }
}

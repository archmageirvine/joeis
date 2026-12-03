package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118047 Column 1 of triangle A118045; also equals a bisection of A118034, which is column 1 of A118032.
 * @author Gregory Morse
 */
public class A118047 extends TriangleSelector {

  /** Construct the sequence. */
  public A118047() {
    super(0, new A118032(), 0, n -> new int[] {2 * n + 2, 1});
  }
}

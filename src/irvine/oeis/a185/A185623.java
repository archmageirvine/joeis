package irvine.oeis.a185;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A185623 Column 3 of triangular matrix T = A185620, which satisfies: T^3 - T^2 + I = SHIFT_LEFT(T).
 * @author Gregory Morse
 */
public class A185623 extends TriangleSelector {

  /** Construct the sequence. */
  public A185623() {
    super(0, new A185620(), 0, n -> new int[] {n + 3, 3});
  }
}

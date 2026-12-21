package irvine.oeis.a185;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A185621 Column 1 of triangular matrix T = A185620, which satisfies: T^3 - T^2 + I = SHIFT_LEFT(T).
 * @author Gregory Morse
 */
public class A185621 extends TriangleSelector {

  /** Construct the sequence. */
  public A185621() {
    super(0, new A185620(), 0, n -> new int[] {n + 1, 1});
  }
}

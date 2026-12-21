package irvine.oeis.a185;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A185622 Column 2 of triangular matrix T = A185620, which satisfies: T^3 - T^2 + I = SHIFT_LEFT(T).
 * @author Gregory Morse
 */
public class A185622 extends TriangleSelector {

  /** Construct the sequence. */
  public A185622() {
    super(0, new A185620(), 0, n -> new int[] {n + 2, 2});
  }
}

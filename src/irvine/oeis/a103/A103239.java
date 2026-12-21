package irvine.oeis.a103;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A103239 Column 0 of triangular matrix T = A103238, which satisfies: T^2 + T = SHIFTUP(T) where diagonal(T)={1,2,3,...}.
 * @author Gregory Morse
 */
public class A103239 extends TriangleSelector {

  /** Construct the sequence. */
  public A103239() {
    super(0, new A103238(), 0, n -> new int[] {n, 0});
  }
}

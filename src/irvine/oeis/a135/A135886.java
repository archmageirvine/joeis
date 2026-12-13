package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135886 Column 1 of triangle Q = A135885; also equals column 0 of Q^2.
 * @author Gregory Morse
 */
public class A135886 extends TriangleSelector {

  /** Construct the sequence. */
  public A135886() {
    super(0, new A135885(), 0, 0, n -> new int[] {n + 1, 1}, true);
  }
}

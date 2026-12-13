package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135887 Column 2 of triangle Q = A135885; also equals column 0 of Q^3 = A135893.
 * @author Gregory Morse
 */
public class A135887 extends TriangleSelector {

  /** Construct the sequence. */
  public A135887() {
    super(0, new A135885(), 0, 0, n -> new int[] {n + 2, 2}, true);
  }
}

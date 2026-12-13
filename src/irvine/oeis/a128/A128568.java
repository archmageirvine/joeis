package irvine.oeis.a128;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A128568 Column 1 of triangle A128567.
 * @author Gregory Morse
 */
public class A128568 extends TriangleSelector {

  /** Construct the sequence. */
  public A128568() {
    super(0, new A128567(), 1, 0, n -> new int[] {n + 2, 1}, false);
  }
}

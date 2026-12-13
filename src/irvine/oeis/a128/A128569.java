package irvine.oeis.a128;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A128569 Column 2 of triangle A128567.
 * @author Gregory Morse
 */
public class A128569 extends TriangleSelector {

  /** Construct the sequence. */
  public A128569() {
    super(0, new A128567(), 1, 0, n -> new int[] {n + 3, 2}, false);
  }
}

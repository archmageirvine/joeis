package irvine.oeis.a136;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A136503 Column 2 of triangle A136502.
 * @author Gregory Morse
 */
public class A136503 extends TriangleSelector {

  /** Construct the sequence. */
  public A136503() {
    super(0, new A136502(), 0, n -> new int[] {n + 2, 2});
  }
}

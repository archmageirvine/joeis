package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111554 Column 1 of triangle A111553.
 * @author Gregory Morse
 */
public class A111554 extends TriangleSelector {

  /** Construct the sequence. */
  public A111554() {
    super(0, new A111553(), 0, n -> new int[] {n + 1, 1});
  }
}

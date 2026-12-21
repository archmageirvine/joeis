package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111555 Column 2 of triangle A111553.
 * @author Gregory Morse
 */
public class A111555 extends TriangleSelector {

  /** Construct the sequence. */
  public A111555() {
    super(0, new A111553(), 0, n -> new int[] {n + 2, 2});
  }
}

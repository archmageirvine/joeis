package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111547 Column 3 of triangle A111544; also found in column 0 of triangle A111549, which equals the matrix logarithm of A111544.
 * @author Gregory Morse
 */
public class A111547 extends TriangleSelector {

  /** Construct the sequence. */
  public A111547() {
    super(0, new A111544(), 0, n -> new int[] {n + 3, 3});
  }
}

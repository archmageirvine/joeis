package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111551 Column 2 of A111549, which is the matrix log of A111544.
 * @author Gregory Morse
 */
public class A111551 extends TriangleSelector {

  /** Construct the sequence. */
  public A111551() {
    super(0, new A111549(), 0, n -> new int[] {n + 2, 2});
  }
}

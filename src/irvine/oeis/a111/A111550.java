package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111550 Column 1 of A111549, which is the matrix log of A111544.
 * @author Gregory Morse
 */
public class A111550 extends TriangleSelector {

  /** Construct the sequence. */
  public A111550() {
    super(0, new A111549(), 0, n -> new int[] {n + 1, 1});
  }
}

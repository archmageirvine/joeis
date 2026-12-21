package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111561 Column 1 of A111560, which is the matrix log of A111553.
 * @author Gregory Morse
 */
public class A111561 extends TriangleSelector {

  /** Construct the sequence. */
  public A111561() {
    super(0, new A111560(), 0, n -> new int[] {n + 1, 1});
  }
}

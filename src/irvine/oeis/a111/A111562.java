package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111562 Column 2 of A111560, which is the matrix log of A111553.
 * @author Gregory Morse
 */
public class A111562 extends TriangleSelector {

  /** Construct the sequence. */
  public A111562() {
    super(0, new A111560(), 0, n -> new int[] {n + 2, 2});
  }
}

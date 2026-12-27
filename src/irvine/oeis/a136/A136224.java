package irvine.oeis.a136;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A136224 Column 3 of triangle A136220; also equals column 0 of U^4 where U = A136228.
 * @author Gregory Morse
 */
public class A136224 extends TriangleSelector {

  /** Construct the sequence. */
  public A136224() {
    super(new A136220(), 0, n -> new int[] {n + 3, 3});
  }
}

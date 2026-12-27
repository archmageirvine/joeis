package irvine.oeis.a136;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A136223 Column 2 of triangle A136220; also equals column 0 of U^3 = A136236 where U = A136228.
 * @author Gregory Morse
 */
public class A136223 extends TriangleSelector {

  /** Construct the sequence. */
  public A136223() {
    super(new A136220(), 0, n -> new int[] {n + 2, 2});
  }
}

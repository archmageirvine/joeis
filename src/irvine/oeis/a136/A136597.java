package irvine.oeis.a136;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A136597 Column 3 of triangle A136595.
 * @author Gregory Morse
 */
public class A136597 extends TriangleSelector {

  /** Construct the sequence. */
  public A136597() {
    super(3, new A136595(), 0, n -> new int[] {n, 3});
  }
}

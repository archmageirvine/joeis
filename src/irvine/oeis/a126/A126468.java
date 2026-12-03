package irvine.oeis.a126;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A126468 Column 2 of triangle A126465.
 * @author Gregory Morse
 */
public class A126468 extends TriangleSelector {

  /** Construct the sequence. */
  public A126468() {
    super(0, new A126465(), 0, n -> new int[] {n + 2, 2});
  }
}

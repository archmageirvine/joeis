package irvine.oeis.a126;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A126466 Column 0 of triangle A126465.
 * @author Gregory Morse
 */
public class A126466 extends TriangleSelector {

  /** Construct the sequence. */
  public A126466() {
    super(0, new A126465(), 0, n -> new int[] {n, 0});
  }
}

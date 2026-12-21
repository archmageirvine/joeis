package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113292 Column 0 of triangle A113290, which is the matrix log of A113287.
 * @author Gregory Morse
 */
public class A113292 extends TriangleSelector {

  /** Construct the sequence. */
  public A113292() {
    super(0, new A113290(), 0, n -> new int[] {n, 0});
  }
}

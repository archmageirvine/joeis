package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113395 Column 0 of triangle A113394, which equals the matrix cube of A113389.
 * @author Gregory Morse
 */
public class A113395 extends TriangleSelector {

  /** Construct the sequence. */
  public A113395() {
    super(0, new A113394(), 0, n -> new int[] {n, 0});
  }
}

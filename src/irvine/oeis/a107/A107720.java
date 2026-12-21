package irvine.oeis.a107;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A107720 Column 0 of triangle A107719.
 * @author Gregory Morse
 */
public class A107720 extends TriangleSelector {

  /** Construct the sequence. */
  public A107720() {
    super(0, new A107719(), 0, n -> new int[] {n, 0});
  }
}

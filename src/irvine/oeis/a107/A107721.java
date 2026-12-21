package irvine.oeis.a107;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A107721 Column 1 of triangle A107719.
 * @author Gregory Morse
 */
public class A107721 extends TriangleSelector {

  /** Construct the sequence. */
  public A107721() {
    super(0, new A107719(), 0, n -> new int[] {n + 1, 1});
  }
}

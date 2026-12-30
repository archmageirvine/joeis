package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152793 Column 2 of triangle A152790.
 * @author Gregory Morse
 */
public class A152793 extends TriangleSelector {

  /** Construct the sequence. */
  public A152793() {
    super(0, new A152790(), 0, n -> new int[] {n + 2, 2});
  }
}

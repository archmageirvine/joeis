package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152403 Column 3 of triangle A152400.
 * @author Gregory Morse
 */
public class A152403 extends TriangleSelector {

  /** Construct the sequence. */
  public A152403() {
    super(0, new A152400(), 0, n -> new int[] {n + 3, 3});
  }
}

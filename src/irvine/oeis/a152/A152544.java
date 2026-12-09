package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152544 Column 2 of triangle A152541.
 * @author Gregory Morse
 */
public class A152544 extends TriangleSelector {

  /** Construct the sequence. */
  public A152544() {
    super(0, new A152541(), 0, n -> new int[] {n + 2, 2});
  }
}

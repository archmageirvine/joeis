package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152543 Column 1 of triangle A152541.
 * @author Gregory Morse
 */
public class A152543 extends TriangleSelector {

  /** Construct the sequence. */
  public A152543() {
    super(0, new A152541(), 0, n -> new int[] {n + 1, 1});
  }
}

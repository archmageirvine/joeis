package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152407 Column 0 of triangle A152406; also, column 1 of matrix square of A152406.
 * @author Gregory Morse
 */
public class A152407 extends TriangleSelector {

  /** Construct the sequence. */
  public A152407() {
    super(0, new A152406(), 0, n -> new int[] {n, 0});
  }
}

package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152408 Column 1 of triangle A152406; also, column 0 of matrix square of A152406.
 * @author Gregory Morse
 */
public class A152408 extends TriangleSelector {

  /** Construct the sequence. */
  public A152408() {
    super(0, new A152406(), 0, n -> new int[] {n + 1, 1});
  }
}

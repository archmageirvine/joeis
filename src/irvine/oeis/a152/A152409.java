package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152409 Column 2 of triangle A152406; also, column 0 of matrix cube of A152406.
 * @author Gregory Morse
 */
public class A152409 extends TriangleSelector {

  /** Construct the sequence. */
  public A152409() {
    super(0, new A152406(), 0, n -> new int[] {n + 2, 2});
  }
}

package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152410 Column 3 of triangle A152406; also, column 0 of matrix 4th power of A152406.
 * @author Gregory Morse
 */
public class A152410 extends TriangleSelector {

  /** Construct the sequence. */
  public A152410() {
    super(0, new A152406(), 0, n -> new int[] {n + 3, 3});
  }
}

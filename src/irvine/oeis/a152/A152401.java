package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152401 Column 1 of triangle A152400; also, column 1 of square array A152405.
 * @author Gregory Morse
 */
public class A152401 extends TriangleSelector {

  /** Construct the sequence. */
  public A152401() {
    super(0, new A152400(), 0, n -> new int[] {n + 1, 1});
  }
}

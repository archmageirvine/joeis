package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152542 Column 0 of triangle A152541.
 * @author Gregory Morse
 */
public class A152542 extends TriangleSelector {

  /** Construct the sequence. */
  public A152542() {
    super(0, new A152541(), 0, n -> new int[] {n, 0});
  }
}

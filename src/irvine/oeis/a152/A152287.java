package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152287 Column 1 of triangle A152285.
 * @author Gregory Morse
 */
public class A152287 extends TriangleSelector {

  /** Construct the sequence. */
  public A152287() {
    super(0, new A152285(), 0, n -> new int[] {n + 1, 1});
  }
}

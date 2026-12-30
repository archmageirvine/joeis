package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152402 Column 2 of triangle A152400.
 * @author Gregory Morse
 */
public class A152402 extends TriangleSelector {

  /** Construct the sequence. */
  public A152402() {
    super(0, new A152400(), 0, n -> new int[] {n + 2, 2});
  }
}

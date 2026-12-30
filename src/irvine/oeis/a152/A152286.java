package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152286 Column 0 of triangle A152285.
 * @author Gregory Morse
 */
public class A152286 extends TriangleSelector {

  /** Construct the sequence. */
  public A152286() {
    super(0, new A152285(), 0, n -> new int[] {n, 0});
  }
}

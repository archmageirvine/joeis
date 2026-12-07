package irvine.oeis.a177;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A177392 Column 1 of triangle A177390.
 * @author Gregory Morse
 */
public class A177392 extends TriangleSelector {

  /** Construct the sequence. */
  public A177392() {
    super(0, new A177390(), 0, n -> new int[] {n + 1, 1});
  }
}

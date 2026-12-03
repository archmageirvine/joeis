package irvine.oeis.a177;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A177391 Column 0 of triangle A177390.
 * @author Gregory Morse
 */
public class A177391 extends TriangleSelector {

  /** Construct the sequence. */
  public A177391() {
    super(0, new A177390(), 0, n -> new int[] {n, 0});
  }
}

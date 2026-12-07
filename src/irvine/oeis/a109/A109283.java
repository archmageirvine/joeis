package irvine.oeis.a109;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A109283 Column 0 of triangle A109282.
 * @author Gregory Morse
 */
public class A109283 extends TriangleSelector {

  /** Construct the sequence. */
  public A109283() {
    super(0, new A109282(), 0, n -> new int[] {n, 0});
  }
}

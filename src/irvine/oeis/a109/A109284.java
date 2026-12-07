package irvine.oeis.a109;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A109284 Column 1 of triangle A109282.
 * @author Gregory Morse
 */
public class A109284 extends TriangleSelector {

  /** Construct the sequence. */
  public A109284() {
    super(0, new A109282(), 0, n -> new int[] {n + 1, 1});
  }
}

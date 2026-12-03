package irvine.oeis.a109;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A109285 Column 2 of triangle A109282.
 * @author Gregory Morse
 */
public class A109285 extends TriangleSelector {

  /** Construct the sequence. */
  public A109285() {
    super(0, new A109282(), 0, n -> new int[] {n + 2, 2});
  }
}

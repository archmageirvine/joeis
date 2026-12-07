package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113353 Column 3 of triangle A113350, also equals column 0 of A113340^8.
 * @author Gregory Morse
 */
public class A113353 extends TriangleSelector {

  /** Construct the sequence. */
  public A113353() {
    super(0, new A113350(), 0, n -> new int[] {n + 3, 3});
  }
}

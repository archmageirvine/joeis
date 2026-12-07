package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113351 Column 1 of triangle A113350, also equals column 0 of A113340^4.
 * @author Gregory Morse
 */
public class A113351 extends TriangleSelector {

  /** Construct the sequence. */
  public A113351() {
    super(0, new A113350(), 0, n -> new int[] {n + 1, 1});
  }
}

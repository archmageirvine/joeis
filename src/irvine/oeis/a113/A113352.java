package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113352 Column 2 of triangle A113350, also equals column 0 of A113340^6.
 * @author Gregory Morse
 */
public class A113352 extends TriangleSelector {

  /** Construct the sequence. */
  public A113352() {
    super(0, new A113350(), 0, n -> new int[] {n + 2, 2});
  }
}

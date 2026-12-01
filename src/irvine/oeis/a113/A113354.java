package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113354 Column 4 of triangle A113350, also equals column 0 of A113340^10.
 * @author Gregory Morse
 */
public class A113354 extends TriangleSelector {

  /** Construct the sequence. */
  public A113354() {
    super(0, new A113350(), 0, n -> new int[] {n + 4, 4});
  }
}

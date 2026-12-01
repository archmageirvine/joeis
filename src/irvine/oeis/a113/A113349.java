package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113349 Column 3 of triangle A113345, also equals column 0 of A113350^7.
 * @author Gregory Morse
 */
public class A113349 extends TriangleSelector {

  /** Construct the sequence. */
  public A113349() {
    super(0, new A113345(), 0, n -> new int[] {n + 3, 3});
  }
}
